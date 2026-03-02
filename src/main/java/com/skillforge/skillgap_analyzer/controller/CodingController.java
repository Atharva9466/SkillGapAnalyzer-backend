package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.dto.CodeSubmitRequest;
import com.skillforge.skillgap_analyzer.entity.CodingTask;
import com.skillforge.skillgap_analyzer.entity.Submission;
import com.skillforge.skillgap_analyzer.repository.CodingTaskRepository;
import com.skillforge.skillgap_analyzer.repository.SubmissionRepository;
import com.skillforge.skillgap_analyzer.repository.UserRepository;
import com.skillforge.skillgap_analyzer.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // Allow all (for dev)
public class CodingController {

    @Autowired
    private CodingTaskRepository taskRepository;

    @Autowired
    private SubmissionRepository submissionRepo;

    @Autowired
    private UserRepository userRepository;
    // ================= SUBMIT SIMPLE ANSWER =================
    @PostMapping("/submit")
    public ResponseEntity<?> submitCode(
            @RequestBody CodeSubmitRequest request
    ) {

        System.out.println("Submit");

        CodingTask task = taskRepository
                .findById(request.getTaskId())
                .orElseThrow(
                        () -> new RuntimeException("Task not found")
                );

        String userOutput = extractOutput(request.getCode());

        String expected = task.getExpectedOutput();

        if (expected == null) {
            return ResponseEntity
                    .status(500)
                    .body(Map.of(
                            "error", "Expected output not set"
                    ));
        }

        boolean correct =
                userOutput.trim().equalsIgnoreCase(
                        expected.trim()
                );

        int reward = task.getCoinReward();

        String email = request.getEmail();


        if (email == null || email.isEmpty()) {
                return ResponseEntity.badRequest().body("Email missing");
        }

        User user = userRepository
                      .findByEmail(email)
                      .orElseThrow(() -> new RuntimeException("User not found"));

        if(correct) {
                Integer coins = user.getCoins();
                if(coins == null) coins = 0;

                user.setCoins(coins + reward);
                userRepository.save(user);
        }

        Submission submission = new Submission();
        submission.setTaskTitle(task.getTitle());
        submission.setCorrect(correct);
        submission.setCoinsEarned(correct ? reward : 0);
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setUser(user);
        submissionRepo.save(submission);

       

        return ResponseEntity.ok(
                Map.of(
                        "correct", correct,
                        "expected", expected,
                        "yourOutput", userOutput
                )
        );
    }


    // ================= RUN CODE (PISTON) =================
    @PostMapping("/run")
    public ResponseEntity<?> runCode(@RequestBody Map<String, String> req) {
        String code = req.get("code");

        if(code == null || code.trim().isEmpty()){
                return ResponseEntity.badRequest().body(Map.of("error", "code is empty"));
        }

        String output = extractOutput(code);

        return ResponseEntity.ok(Map.of("stdout", output));
    }


    // ================= OUTPUT PARSER =================
    private String extractOutput(String code) {

        // Java: System.out.println("Hello");
        if (code.contains("println")) {

            int start = code.indexOf("\"");
            int end = code.lastIndexOf("\"");

            if (start != -1 && end != -1 && end > start) {
                return code.substring(start + 1, end);
            }
        }

        // Python: print("Hello")
        if (code.contains("print")) {

            int start = code.indexOf("\"");
            int end = code.lastIndexOf("\"");

            if (start != -1 && end != -1 && end > start) {
                return code.substring(start + 1, end);
            }
        }

        return "";
    }
}