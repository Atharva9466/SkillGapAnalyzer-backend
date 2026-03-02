package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.ai.InterviewQuestionService;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/interview")
@CrossOrigin(origins = "http://localhost:3000")
public class InterviewController {
    
    private final InterviewQuestionService service;

    public InterviewController(InterviewQuestionService service){
        this.service = service;
    }

    @GetMapping("/questions")
    public List<String> getQuestions(@RequestParam String role) {
        return service.generatedQuestions(role);
    }
    
}
