package com.inn.mirzas_ai.repository;

import com.inn.mirzas_ai.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserInfo, UUID> {
    Optional<UserInfo> findByEmailAndIsVerified(String email,boolean flag);
}
