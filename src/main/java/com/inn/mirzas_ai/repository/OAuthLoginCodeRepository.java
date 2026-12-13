package com.inn.mirzas_ai.repository;

import com.inn.mirzas_ai.model.OAuthLoginCode;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface OAuthLoginCodeRepository extends JpaRepository<OAuthLoginCode, UUID> {
    Optional<OAuthLoginCode> findByCodeHash(String codeHash);
}
