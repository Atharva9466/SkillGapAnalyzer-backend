package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.UserSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserSkillRepository extends JpaRepository<UserSkill, Long> {
    List<UserSkill> findByUserId(Long userId);
    boolean existsByUserIdAndSkillName(Long userId, String skillName);
}
