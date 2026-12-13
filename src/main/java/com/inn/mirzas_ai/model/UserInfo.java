package com.inn.mirzas_ai.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name="user_info")
public class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true,nullable = false)
    private String email;

    private UserRole role;

    private String provider;

    private String password;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;

    private boolean isVerified;

    @PrePersist
    public void onCreate(){
        this.createdAt=LocalDateTime.now();
        this.updateAt=this.createdAt;
    }

    @PreUpdate
    public void onUpdate(){
        this.updateAt=LocalDateTime.now();
    }
}
