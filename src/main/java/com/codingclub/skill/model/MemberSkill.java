package com.codingclub.skill.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "member_skills")
@Data
public class MemberSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;
}
