package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.OtpCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpCode, Long> {

    Optional<OtpCode> findTopByUserEmailAndUsedFalseOrderByExpiresAtDesc(
        String userEmail
    );
}
