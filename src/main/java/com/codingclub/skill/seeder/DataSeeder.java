package com.codingclub.skill.seeder;

import com.codingclub.skill.model.Skill;
import com.codingclub.skill.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final SkillRepository skillRepository;

    record SkillData(String name, String category) {}

    @Override
    public void run(String... args) {
        log.info("🛠️ Checking skills seeder...");

        List<SkillData> skills = List.of(
            new SkillData("C", "Language"),
            new SkillData("C++", "Language"),
            new SkillData("Java", "Language"),
            new SkillData("Python", "Language"),
            new SkillData("JavaScript", "Language"),
            new SkillData("TypeScript", "Language"),
            new SkillData("Go", "Language"),
            new SkillData("Rust", "Language"),
            new SkillData("Kotlin", "Language"),
            new SkillData("Swift", "Language"),
            new SkillData("PHP", "Language"),
            new SkillData("SQL", "Language"),
            new SkillData("R", "Language"),
            new SkillData("Bash", "Language"),

            new SkillData("React", "Framework"),
            new SkillData("Next.js", "Framework"),
            new SkillData("Vue.js", "Framework"),
            new SkillData("Nuxt.js", "Framework"),
            new SkillData("Angular", "Framework"),
            new SkillData("Svelte", "Framework"),
            new SkillData("Node.js", "Backend Framework"),
            new SkillData("Express.js", "Backend Framework"),
            new SkillData("NestJS", "Backend Framework"),
            new SkillData("Django", "Backend Framework"),
            new SkillData("Flask", "Backend Framework"),
            new SkillData("Spring Boot", "Backend Framework"),
            new SkillData("FastAPI", "Backend Framework"),
            new SkillData("Laravel", "Backend Framework"),
            new SkillData("Ruby on Rails", "Backend Framework"),

            new SkillData("React Native", "Mobile"),
            new SkillData("Flutter", "Mobile"),
            new SkillData("Android Studio", "Mobile"),
            new SkillData("SwiftUI", "Mobile"),

            new SkillData("PostgreSQL", "Database"),
            new SkillData("MySQL", "Database"),
            new SkillData("SQLite", "Database"),
            new SkillData("MongoDB", "Database"),
            new SkillData("Redis", "Database"),
            new SkillData("Firebase", "Database"),
            new SkillData("Supabase", "Database"),
            new SkillData("Prisma ORM", "ORM"),
            new SkillData("Drizzle ORM", "ORM"),
            new SkillData("Sequelize", "ORM"),

            new SkillData("Docker", "DevOps"),
            new SkillData("Kubernetes", "DevOps"),
            new SkillData("AWS", "Cloud"),
            new SkillData("Azure", "Cloud"),
            new SkillData("Google Cloud", "Cloud"),
            new SkillData("Vercel", "Cloud"),
            new SkillData("Netlify", "Cloud"),
            new SkillData("CI/CD", "DevOps"),
            new SkillData("GitHub Actions", "DevOps"),

            new SkillData("TensorFlow", "AI/ML"),
            new SkillData("PyTorch", "AI/ML"),
            new SkillData("Keras", "AI/ML"),
            new SkillData("Scikit-learn", "AI/ML"),
            new SkillData("Pandas", "Data"),
            new SkillData("NumPy", "Data"),
            new SkillData("Matplotlib", "Data"),
            new SkillData("OpenCV", "AI/ML"),
            new SkillData("NLTK", "AI/ML"),
            new SkillData("LangChain", "AI/ML"),
            new SkillData("OpenAI API", "AI/ML"),

            new SkillData("Figma", "Design"),
            new SkillData("Adobe XD", "Design"),
            new SkillData("Canva", "Design"),
            new SkillData("Tailwind CSS", "UI"),
            new SkillData("Bootstrap", "UI"),
            new SkillData("Framer Motion", "UI"),
            new SkillData("ShadCN/UI", "UI"),

            new SkillData("Git", "Tool"),
            new SkillData("GitHub", "Tool"),
            new SkillData("VS Code", "Tool"),
            new SkillData("Jira", "Tool"),
            new SkillData("Notion", "Tool"),
            new SkillData("Postman", "Tool"),
            new SkillData("Linux", "Tool"),

            new SkillData("Penetration Testing", "Cybersecurity"),
            new SkillData("Ethical Hacking", "Cybersecurity"),
            new SkillData("Blockchain", "Emerging Tech"),
            new SkillData("Solidity", "Emerging Tech"),
            new SkillData("Raspberry Pi", "IoT"),
            new SkillData("Arduino", "IoT"),
            new SkillData("Unity", "Game Dev"),
            new SkillData("Unreal Engine", "Game Dev")
        );

        int skillsAdded = 0;
        for (SkillData data : skills) {
            if (skillRepository.findByName(data.name()).isEmpty()) {
                Skill skill = new Skill();
                skill.setName(data.name());
                skill.setCategory(data.category());
                skillRepository.save(skill);
                skillsAdded++;
            }
        }
        
        log.info("✅ Seeded {} new skills. Total checked: {}", skillsAdded, skills.size());
    }
}
