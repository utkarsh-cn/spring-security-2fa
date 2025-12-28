package com.example.Login_System.repository;

import com.example.Login_System.model.TwoFactorCode;
import com.example.Login_System.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TwoFactorCodeRepository extends JpaRepository<TwoFactorCode, Long> {
    Optional<TwoFactorCode> findByUserAndCode(User user, String code);
    void deleteByUser(User user);
}
