package com.inn.mirzas_ai.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(name="oauth_login_codes")
public class OAuthLoginCode {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String codeHash;

    @Column(name="user_id",nullable = false)
    private UUID user;

    private Instant expiresAt;
}
