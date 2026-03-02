package com.skillforge.skillgap_analyzer.ai;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MockInterviewService {

    private static final Map<String, List<String>> KEYWORDS = Map.of(
        "spring boot", List.of("spring", "boot", "java", "microservice", "api"),
        "rest api", List.of("http", "get", "post", "json", "request", "response"),
        "jpa", List.of("hibernate", "entity", "table", "database", "orm"),
        "jwt", List.of("token", "authentication", "security", "header"),
        "docker", List.of("container", "image", "deploy", "server"),
        "react", List.of("component", "states", "props", "jsx"),
        "css", List.of("style", "layout", "flexbox", "responsive"),
        "sql", List.of("select", "join", "table", "query")
    );

    public Map<String, Object> analyzeAnswer(
            String question,
            String answer
    ) {

        Map<String, Object> result = new HashMap<>();

        if(answer == null || answer.trim().isEmpty()){
            result.put("score", 0);
            result.put("feedback", "Please write an answer.");
            return result;
        }

        question = question.toLowerCase();
        answer = answer.toLowerCase();

        int matchedWords = 0;

        for(String key : KEYWORDS.keySet()){
            if(question.contains(key)){
                List<String> words = KEYWORDS.get(key);

                for(String w : words){
                    if(answer.contains(w)){
                        matchedWords++;
                    }
                }

                break;
            }
        }

        int score;
        String feedback;

        if(matchedWords >= 4){
            score = 90;
            feedback = "Excellent answer. Very relevant and detailed.";
        }
        else if(matchedWords >= 2){
            score = 70;
            feedback = "Good answer. Try adding more technical explanation.";
        }
        else if(matchedWords == 1){
            score = 50;
            feedback = "Basic Understanding. Improve Explanation.";
        }
        else{
            score = 25;
            feedback = "Answer is not related to the question.";
        }

        result.put("score", score);
        result.put("feedback", feedback);

        return result;
    }
}