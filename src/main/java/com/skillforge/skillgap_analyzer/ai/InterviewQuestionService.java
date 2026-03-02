package com.skillforge.skillgap_analyzer.ai;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class InterviewQuestionService {
    
    public List<String> generatedQuestions(String role) {

        List<String> base = InterviewQuestionData.QUESTIONS.getOrDefault(role, new ArrayList<>());

        List<String> mutableList = new ArrayList<>(base);

        Collections.shuffle(mutableList);

        return mutableList.stream().limit(5).toList();
    }
}
