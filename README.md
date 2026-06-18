# 💻 Skill Service

The Skill Service tracks developer technologies, languages, and endorsements.

## 🏗️ Architecture Flow

```mermaid
erDiagram
    SKILL {
        Long id PK
        String name
        String category
    }
    USER_SKILL {
        Long user_id
        Long skill_id
        Integer endorsement_count
    }
    SKILL ||--o{ USER_SKILL : possesses
```

## 🔑 Key Responsibilities
- **Skill Taxonomy**: Maintaining a master list of technologies (Java, Python, React).
- **User Skills**: Tracking which users possess which skills.
- **Endorsements**: Managing the logic for developers endorsing each other's abilities.

## ⚙️ Environment Variables
Required variables in `.env`:
- `SKILL_DB_URL`
- `SKILL_DB_USERNAME`
- `SKILL_DB_PASSWORD`

## 🛠️ Tech Stack
- **Database**: PostgreSQL (`skill_db`)
- **Port**: `8085`
