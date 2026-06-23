package com.akshat.ai_code_review_assistant.controller;

import com.akshat.ai_code_review_assistant.service.WebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhooks")
@RequiredArgsConstructor
public class GitHubWebhookController {

    private final WebhookService webhookService;

    @PostMapping("/github")
    public ResponseEntity<Void> receive(
            @RequestHeader("X-GitHub-Event") String event,
            @RequestBody String payload) {

        webhookService.handle(event, payload);

        return ResponseEntity.ok().build();
    }
}
