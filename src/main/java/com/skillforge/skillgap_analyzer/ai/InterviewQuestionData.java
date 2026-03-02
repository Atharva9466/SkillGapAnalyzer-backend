package com.skillforge.skillgap_analyzer.ai;

import java.util.*;

public class InterviewQuestionData {
    
    public static final Map<String, List<String>> QUESTIONS = Map.of(
        "Backend Developer", List.of(
            "What is Spring Boot?",
            "Explain Rest API.",
            "Difference Between JPA and Hibernate.",
            "What is Dependency Injection?",
            "Explain Microservices",
            "How does JWT authentication work?",
            "What is Docker?",
            "Explain ACID properties."
        ),

        "Frontend Developer", List.of(
            "What is React?",
            "Explain Virtual DOM.",
            "Difference between state and props.",
            "What are hooks?",
            "Explain Redux.",
            "What is Responsive Design?",
            "Explain CSS Flexbox.",
            "What is Webpack?"
        ),

        "Full Stack Developer", List.of(
            "Explain MVC architecture.",
            "How frontend communicates with backend?",
            "What is RESTful service?",
            "Explain JWT.",
            "What is CORS?",
            "Explain database normalization.",
            "How do you deploy apps?",
            "Explain Git Workflow."
        ),

        "Data Analyst", List.of(
            "What is Data Cleaning?",
            "Explain SQL Joins.",
            "What is Power BI?",
            "What is Regression?",
            "Explain Data Visualization.",
            "What is Normal Distribution?",
            "Difference between OLTP and OLAP.",
            "Explain KPI."
        )
    );
}
