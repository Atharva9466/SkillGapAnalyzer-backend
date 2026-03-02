package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.UserTaskProgress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTaskProgressRepository
        extends JpaRepository<UserTaskProgress, Long> {

    boolean existsByUserIdAndTaskId(Long userId, Long taskId);
}