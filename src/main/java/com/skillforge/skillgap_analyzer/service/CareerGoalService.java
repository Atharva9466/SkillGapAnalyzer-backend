package com.skillforge.skillgap_analyzer.service;

import com.skillforge.skillgap_analyzer.entity.CareerGoal;
import com.skillforge.skillgap_analyzer.repository.CareerGoalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareerGoalService {
    
    private final CareerGoalRepository repository;

    public CareerGoalService(CareerGoalRepository repository){
        this.repository = repository;
    }

    public List<CareerGoal> getAllGoals() {
        return repository.findAll();
    }
}
