package com.skillforge.skillgap_analyzer.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coding_tasks")
public class CodingTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String problem;

    private String expectedOutput;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String difficulty;

    @Column(name = "sample_input", columnDefinition = "TEXT")
    private String sampleInput;

    @Column(name = "sample_output", columnDefinition = "TEXT")
    private String sampleOutput;

    @Column(columnDefinition = "TEXT")
    private String solution;

    @Column(name = "coin_reward")
    private int coinReward;

    // ===== GETTERS & SETTERS =====

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getExpectedOutput() { return expectedOutput; }

    public void setExpectedOutput() { this.expectedOutput = expectedOutput; }

    public String getDifficulty() { return difficulty; }

    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getSampleInput() { return sampleInput; }

    public void setSampleInput(String sampleInput) { this.sampleInput = sampleInput; }

    public String getSampleOutput() { return sampleOutput; }

    public void setSampleOutput(String sampleOutput) { this.sampleOutput = sampleOutput; }

    public String getSolution() { return solution; }

    public void setSolution(String solution) { this.solution = solution; }

    public int getCoinReward() { return coinReward; }

    public void setCoinReward(int coinReward) { this.coinReward = coinReward; }
}