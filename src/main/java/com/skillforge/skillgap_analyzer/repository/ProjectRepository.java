package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.UserProject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository
        extends JpaRepository<UserProject, Long> {

    List<UserProject> findByUserId(Long userId);
}