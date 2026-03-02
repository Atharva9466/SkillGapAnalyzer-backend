package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.ai.MockInterviewService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/mock")
@CrossOrigin(origins = "http://localhost:3000")
public class MockInterviewController {

    private final MockInterviewService service;

    public MockInterviewController(
            MockInterviewService service
    ){
        this.service = service;
    }

    @PostMapping("/analyze")
    public Map<String,Object> analyze(
            @RequestParam String question,
            @RequestParam String answer
    ){
        return service.analyzeAnswer(question, answer);
    }
}