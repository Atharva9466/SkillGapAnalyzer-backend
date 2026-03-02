package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.User;
import com.skillforge.skillgap_analyzer.entity.CodingTask;
import com.skillforge.skillgap_analyzer.entity.Submission;
import com.skillforge.skillgap_analyzer.repository.UserRepository;
import com.skillforge.skillgap_analyzer.repository.CodingTaskRepository;
import com.skillforge.skillgap_analyzer.repository.SubmissionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CodingTaskRepository taskRepo;

    @Autowired
    private SubmissionRepository submissionRepo;

    // ===== USERS =====
    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userRepo.findAll()
                  .stream()
                  .filter(u -> ! "ADMIN".equals(u.getRole()))
                  .toList();
    }

    @GetMapping("/history/{userId}")
    public List<Submission> getUserHistory(@PathVariable Long userId) {

        return submissionRepo.findByUser_Id(userId);
    }
    
    @GetMapping("/analytics")
    public Map<String, Object> getAnalytics() {
        long totalUsers = userRepo.count();

        long totalSubmissions = submissionRepo.count();

        long correctSubmissions = submissionRepo.findAll().stream().filter(Submission::isCorrect).count();

        long wrongSubmissions = totalSubmissions - correctSubmissions;

        int totalCoins = userRepo.findAll().stream().map(u -> u.getCoins() == null ? 0 : u.getCoins()).reduce(0,  Integer::sum);

        double successRate = totalSubmissions == 0 ? 0 : (correctSubmissions * 100.0 / totalSubmissions);

        return Map.of(
            "totalUsers", totalUsers,
            "totalSubmissions", totalSubmissions,
            "correctSubmissions", correctSubmissions,
            "wrongSubmissions", wrongSubmissions,
            "successRate", Math.round(successRate),
            "totalCoins", totalCoins
        );
    }
    

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id){
        userRepo.deleteById(id);
    }

    // ===== TASKS =====
    @PostMapping("/tasks")
    public CodingTask addTask(@RequestBody CodingTask task){
        return taskRepo.save(task);
    }

    @PutMapping("/tasks/{id}")
    public CodingTask updateTask(
        @PathVariable Long id,
        @RequestBody CodingTask t){

        CodingTask task =
            taskRepo.findById(id).orElseThrow();

        task.setTitle(t.getTitle());
        task.setDescription(t.getDescription());
        task.setDifficulty(t.getDifficulty());
        task.setCoinReward(t.getCoinReward());

        return taskRepo.save(task);
    }

    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable Long id){
        taskRepo.deleteById(id);
    }

    // ===== ANALYTICS =====
    @GetMapping("/stats")
    public Map<String,Object> stats(){

        long users = userRepo.count();
        long tasks = taskRepo.count();

        Integer coins =
          userRepo.findAll()
          .stream()
          .map(u -> u.getCoins() == null ? 0 : u.getCoins())
          .reduce(0,Integer::sum);

        return Map.of(
          "users", users,
          "tasks", tasks,
          "coins", coins
        );
    }
}