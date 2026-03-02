package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.service.ResumeService;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {
    
    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService){
        this.resumeService = resumeService;
    }

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadResume(@RequestParam String email) throws Exception {
        
        byte[] pdf = resumeService.generateResume(email);

        return ResponseEntity.ok()
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=resume.pdf"
            )
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdf);
    }
    
}
