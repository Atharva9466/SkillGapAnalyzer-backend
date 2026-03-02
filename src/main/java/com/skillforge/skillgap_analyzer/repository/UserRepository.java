package com.skillforge.skillgap_analyzer.repository;

import com.skillforge.skillgap_analyzer.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
    List<User> findTop10ByOrderByCoinsDesc();
}
