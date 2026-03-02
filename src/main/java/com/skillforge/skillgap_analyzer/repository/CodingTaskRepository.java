package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.CodingTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CodingTaskRepository
        extends JpaRepository<CodingTask, Long> {

    List<CodingTask> findByDifficulty(String difficulty);
}