package com.mohit.aireview.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mohit.aireview.client.OllamaClient;
import com.mohit.aireview.dto.ReviewResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CodeReviewService {

    private final OllamaClient ollamaClient;
    private final ObjectMapper objectMapper;

    public CodeReviewService(OllamaClient ollamaClient,
                             ObjectMapper objectMapper) {
        this.ollamaClient = ollamaClient;
        this.objectMapper = objectMapper;
    }

    public Mono<ReviewResponse> review(String code) {

        String prompt = buildPrompt(code);

        return ollamaClient.generate(prompt)
                .map(this::sanitize)
                .map(this::parseJson);
    }

    private ReviewResponse parseJson(String json) {
        try {
            return objectMapper.readValue(json, ReviewResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse model response", e);
        }
    }

    private String buildPrompt(String code) {
        return """
                You are a strict code review engine.

                Analyze the following code.

                Return ONLY valid JSON with this structure:

                {
                  "summary": "...",
                  "timeComplexity": "...",
                  "spaceComplexity": "...",
                  "issues": ["...", "..."],
                  "optimizedCode": "...",
                  "unitTests": "..."
                }

                Keep summary short.
                No markdown.
                No explanation outside JSON.

                Code:
                %s
                """.formatted(code);
    }

    private String sanitize(String raw) {
        return raw
                .replace("```json", "")
                .replace("```", "")
                .trim();
    }
}