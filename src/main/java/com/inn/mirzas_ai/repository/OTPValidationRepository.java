package com.inn.mirzas_ai.repository;

import com.inn.mirzas_ai.model.OTPValidationModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OTPValidationRepository extends JpaRepository<OTPValidationModel, UUID> {

    public Optional<OTPValidationModel> findFirstByUserIdOrderByIdDesc(UUID userId);
}
