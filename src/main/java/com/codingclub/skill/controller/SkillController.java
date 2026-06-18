package com.codingclub.skill.controller;

import com.codingclub.common.exception.UnauthorizedException;
import com.codingclub.skill.model.Skill;
import com.codingclub.skill.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @GetMapping
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Skill> getSkillById(@PathVariable Long id) {
        return ResponseEntity.ok(skillService.getSkillById(id));
    }

    @PostMapping
    public ResponseEntity<Skill> createSkill(
            @RequestHeader("X-User-Role") String userRole,
            @RequestBody Skill skill) {
        if (!"ADMIN".equals(userRole)) {
            throw new UnauthorizedException("Admin access required");
        }
        return ResponseEntity.ok(skillService.createSkill(skill));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Skill> updateSkill(
            @RequestHeader("X-User-Role") String userRole,
            @PathVariable Long id,
            @RequestBody Skill skill) {
        if (!"ADMIN".equals(userRole)) {
            throw new UnauthorizedException("Admin access required");
        }
        return ResponseEntity.ok(skillService.updateSkill(id, skill));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkill(
            @RequestHeader("X-User-Role") String userRole,
            @PathVariable Long id) {
        if (!"ADMIN".equals(userRole)) {
            throw new UnauthorizedException("Admin access required");
        }
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}
