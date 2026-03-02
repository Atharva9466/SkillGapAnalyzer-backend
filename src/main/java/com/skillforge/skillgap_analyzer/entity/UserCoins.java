package com.skillforge.skillgap_analyzer.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_coins")
public class UserCoins {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "total_coins")
    private int totalCoins;

    private int level;

    // ===== GETTERS & SETTERS =====

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public int getTotalCoins() { return totalCoins; }

    public void setTotalCoins(int totalCoins) { this.totalCoins = totalCoins; }

    public int getLevel() { return level; }

    public void setLevel(int level) { this.level = level; }
}