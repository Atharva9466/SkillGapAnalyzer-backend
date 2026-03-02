package com.skillforge.skillgap_analyzer.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/learning")
@CrossOrigin(origins = "http://localhost:3000")
public class LearningController {
    
    private static final Map<String, List<String>> LEARNING_PATH = new HashMap<>();

    static{
        LEARNING_PATH.put("java", List.of(
            "Learn Core Java (OOP, COLLECTIONS)",
            "Practise on HackerRank / Leetcode",
            "Learn Spring Boot",
            "Build Rest APIs",
            "Create Mini Projects"
        ));

        LEARNING_PATH.put("javascript", List.of(
            "Learn JS Basics (Varables, Loops)",
            "Learn DOM & Events",
            "Learn ES6+",
            "Practice on FreeCodeCamp",
            "Build React Apps"
        ));

        LEARNING_PATH.put("spring boot", List.of(
            "Learning Spring Core",
            "Learn JPA & Hibernate",
            "Create Rest APIs",
            "Connect PostgreSQL",
            "Build Microservices"
        ));

        LEARNING_PATH.put("react", List.of(
            "Learn Components & Hooks",
            "State Management",
            "API Integration",
            "Project Building",
            "Deploy App"
        ));

        LEARNING_PATH.put("sql", List.of(
            "Learn SELECt / JOIN",
            "Practice Queries",
            "Indexes and Optimization",
            "PostgreSQL Practice"
        ));
    }

    @PostMapping("/path")
    public Map<String , List<String>> getLearningPath(@RequestBody List<String> missingSkills) {
        
        Map<String, List<String>> result = new HashMap<>();

        for(String skill : missingSkills){

            String key = skill.trim().toLowerCase();

            if(LEARNING_PATH.containsKey(key)){
                result.put(skill, LEARNING_PATH.get(key));
            } else {
                result.put(skill, List.of(
                    "Search tutorials on YouTube",
                    "Practice Online",
                    "Build small projects"
                ));
            }
        }
        
        return result;
    }
    
}
