package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.User;
import com.skillforge.skillgap_analyzer.entity.UserSkill;
import com.skillforge.skillgap_analyzer.repository.UserRepository;
import com.skillforge.skillgap_analyzer.repository.UserSkillRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "http://localhost:3000") // React allow
public class SkillController {

    private final UserRepository userRepository;
    private final UserSkillRepository skillRepository;

    public SkillController(UserRepository userRepository,
                           UserSkillRepository skillRepository) {

        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
    }

    // =========================================
    // ADD SKILL
    // =========================================
    @PostMapping("/add")
    public ResponseEntity<String> addSkill(

            @RequestParam String email,
            @RequestParam String skill,
            @RequestParam String type


    ) {

        // Find user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + email));

        // Avoid duplicate skill
        boolean exists =
                skillRepository.existsByUserIdAndSkillName(
                        user.getId(), skill);

        if (exists) {
            return ResponseEntity
                    .badRequest()
                    .body("Skill already exists");
        }

        // Create skill object
        UserSkill userSkill = new UserSkill();

        userSkill.setSkillName(skill);
        userSkill.setSkillType(type);   // TECH / SOFT
        userSkill.setUser(user);

        // Save to DB
        skillRepository.save(userSkill);

        return ResponseEntity.ok("Skill saved successfully");
    }


    // =========================================
    // GET ALL USER SKILLS
    // =========================================
    @GetMapping("/list")
    public List<UserSkill> getUserSkills(
            @RequestParam String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return skillRepository.findByUserId(user.getId());
    }


    // =========================================
    // DELETE SKILL
    // =========================================
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSkill(
            @PathVariable Long id
    ) {

        if (!skillRepository.existsById(id)) {

            return ResponseEntity
                    .badRequest()
                    .body("Skill not found");
        }

        skillRepository.deleteById(id);

        return ResponseEntity.ok("Skill deleted");
    }
}