package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.CareerGoal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareerGoalRepository extends JpaRepository<CareerGoal, Long> {
    
}
