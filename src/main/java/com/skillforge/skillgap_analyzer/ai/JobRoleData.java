package com.skillforge.skillgap_analyzer.ai;

import java.util.*;

public class JobRoleData {

    public static final Map<String, List<String>> ROLE_SKILLS = Map.of(
        "Backend Developer", List.of(
            "Java", "Spring Boot", "SQL", "REST API", "Git", "Docker"
        ),
        "Frontend Developer", List.of(
            "HTML", "CSS", "JavaScript", "React", "Git"
        ),
        "Full Stack Developer", List.of(
            "Java", "Spring Boot", "React", "SQL", "Git"
        ),
        "Data Analyst", List.of(
            "Python", "SQL", "Power BI", "Statistics"
        )
    );
}