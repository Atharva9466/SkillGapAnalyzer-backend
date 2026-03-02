package com.skillforge.skillgap_analyzer.dto;

import lombok.Data;

@Data
public class SkillRequest {
    private Long skillId;
    private String level;
    private int experienceMonths;
}

