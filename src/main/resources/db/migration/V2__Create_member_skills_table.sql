CREATE TABLE IF NOT EXISTS member_skills (
    id BIGSERIAL PRIMARY KEY,
    member_id BIGINT NOT NULL,
    skill_id BIGINT NOT NULL,
    CONSTRAINT fk_skill_id FOREIGN KEY (skill_id) REFERENCES skills(id)
);
