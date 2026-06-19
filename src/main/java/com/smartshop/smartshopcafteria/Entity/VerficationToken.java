package com.smartshop.smartshopcafteria.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class VerficationToken {
    @Entity
    @Table(name = "verificationToken")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor

    public class VerificationToken{

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true)
        private String token;

        @Column(nullable = false)
        private LocalDateTime expiryDate;


        @OneToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "User_id", nullable = false)
        private User user;
    }
}
