package com.codingclub.skill.service;

import com.codingclub.skill.model.Skill;
import com.codingclub.skill.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SkillServiceTest {

    @Mock
    private SkillRepository skillRepository;

    @InjectMocks
    private SkillService service;

    @Test
    void testContextLoads() {
        assertNotNull(service);
    }

    @Test
    void createSkill_ShouldThrowException_WhenSkillAlreadyExists() {
        // Arrange
        Skill skill = new Skill();
        skill.setName("Java");
        when(skillRepository.findByName("Java")).thenReturn(Optional.of(skill));

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.createSkill(skill);
        });

        assertEquals("Skill already exists with name: Java", exception.getMessage());
    }
}
