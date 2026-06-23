package com.akshat.ai_code_review_assistant.repository;

import com.akshat.ai_code_review_assistant.domain.PullRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PullRequestRepository
        extends JpaRepository<PullRequestEntity, UUID> {
}