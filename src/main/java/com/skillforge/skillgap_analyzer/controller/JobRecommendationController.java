package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.ai.JobRecommendationService;
import com.skillforge.skillgap_analyzer.entity.*;
import com.skillforge.skillgap_analyzer.repository.*;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000")
public class JobRecommendationController {

    private final JobRecommendationService service;
    private final UserRepository userRepo;
    private final UserSkillRepository skillRepo;

    public JobRecommendationController(
            JobRecommendationService service,
            UserRepository userRepo,
            UserSkillRepository skillRepo
    ) {
        this.service = service;
        this.userRepo = userRepo;
        this.skillRepo = skillRepo;
    }

    @GetMapping("/recommend")
    public List<Map<String, Object>> recommendJobs(
            @RequestParam String email
    ) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<UserSkill> skills =
                skillRepo.findByUserId(user.getId());

        List<String> skillNames = skills.stream()
                .map(UserSkill::getSkillName)
                .toList();

        return service.recommendJobs(skillNames);
    }
}