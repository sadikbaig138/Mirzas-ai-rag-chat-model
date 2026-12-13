package com.inn.mirzas_ai.repository;

import com.inn.mirzas_ai.model.Conversations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ConversationRepository extends JpaRepository<Conversations, UUID> {
    public List<Conversations> findAllByUserInfo(UUID userId);
}
