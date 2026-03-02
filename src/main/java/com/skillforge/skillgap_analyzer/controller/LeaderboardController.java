package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.User;
import com.skillforge.skillgap_analyzer.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/leaderboard")
@CrossOrigin(origins = "http://localhost:3000")
public class LeaderboardController {
    
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/top10")
    public List<User> getTop10Users() {
        return userRepository.findTop10ByOrderByCoinsDesc();
    }
    
}
