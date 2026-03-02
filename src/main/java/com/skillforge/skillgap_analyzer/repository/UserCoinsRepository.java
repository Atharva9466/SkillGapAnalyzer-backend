package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.UserCoins;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserCoinsRepository
        extends JpaRepository<UserCoins, Long> {

    Optional<UserCoins> findByUserId(Long userId);
}