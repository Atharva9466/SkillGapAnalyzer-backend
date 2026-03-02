package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.Submission;
import com.skillforge.skillgap_analyzer.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByUser_Id(Long userId);

    long countByUser(User user);
}