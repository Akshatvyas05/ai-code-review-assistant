package com.akshat.ai_code_review_assistant.service;

import com.akshat.ai_code_review_assistant.domain.PullRequestEntity;
import com.akshat.ai_code_review_assistant.repository.PullRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WebhookService {

    private final PullRequestRepository repository;

    public void handle(String event, String payload) {

        PullRequestEntity entity =
                PullRequestEntity.builder()
                        .id(UUID.randomUUID())
                        .eventType(event)
                        .payload(payload)
                        .createdAt(LocalDateTime.now())
                        .build();

        repository.save(entity);
    }
}