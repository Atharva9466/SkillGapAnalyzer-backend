package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.*;
import com.skillforge.skillgap_analyzer.repository.*;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
public class ProjectController {

    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;

    public ProjectController(ProjectRepository projectRepo,
                             UserRepository userRepo) {
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
    }

    // ================= ADD PROJECT =================
    @PostMapping("/add")
    public String addProject(
            @RequestParam String email,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String technologies
    ) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        UserProject p = new UserProject();

        p.setUserId(user.getId());
        p.setTitle(title);
        p.setDescription(description);
        p.setTechnologies(technologies);

        projectRepo.save(p);

        return "Project saved";
    }

    // ================= GET PROJECTS =================
    @GetMapping("/list")
    public List<UserProject> getProjects(
            @RequestParam String email
    ) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return projectRepo.findByUserId(user.getId());
    }

    // ================= DELETE PROJECT =================
    @DeleteMapping("/delete/{id}")
    public String deleteProject(@PathVariable Long id) {

        projectRepo.deleteById(id);

        return "Deleted";
    }
}