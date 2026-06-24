package com.codingclub.skill.service;

import com.codingclub.common.exception.ResourceNotFoundException;
import com.codingclub.skill.model.Skill;
import com.codingclub.skill.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public Skill getSkillById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with ID: " + id));
    }

    public Skill createSkill(Skill skill) {
        if (skillRepository.findByName(skill.getName()).isPresent()) {
            throw new IllegalArgumentException("Skill already exists with name: " + skill.getName());
        }
        return skillRepository.save(skill);
    }

    public Skill updateSkill(Long id, Skill updatedData) {
        Skill existingSkill = getSkillById(id);
        
        if (updatedData.getName() != null) existingSkill.setName(updatedData.getName());
        if (updatedData.getCategory() != null) existingSkill.setCategory(updatedData.getCategory());
        
        return skillRepository.save(existingSkill);
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }
}
