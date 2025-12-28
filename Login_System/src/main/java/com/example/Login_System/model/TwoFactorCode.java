package com.example.Login_System.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "two_factor_codes")
public class TwoFactorCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;   // The OTP or 2FA code

    @Column(nullable = false)
    private LocalDateTime expiry;  // Expiration timestamp of the code

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore  // Prevents cyclic serialization problems if User references TwoFactorCode
    private User user;  // The user associated with this 2FA code

    // Default constructor for JPA
    public TwoFactorCode() {}

    // Convenience constructor
    public TwoFactorCode(String code, LocalDateTime expiry, User user) {
        this.code = code;
        this.expiry = expiry;
        this.user = user;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
