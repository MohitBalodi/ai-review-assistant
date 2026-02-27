package com.mohit.aireview.client;

import com.mohit.aireview.dto.OllamaRequest;
import com.mohit.aireview.dto.OllamaResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class OllamaClient {

    private final WebClient webClient;

    public OllamaClient() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:11434")
                .build();
    }

    public Mono<String> generate(String prompt) {

        OllamaRequest request = new OllamaRequest(
                "mistral",
                prompt,
                false
        );

        return webClient.post()
                .uri("/api/generate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(OllamaResponse.class)
                .map(response -> {
                    if (response == null || response.getResponse() == null) {
                        throw new RuntimeException("Empty response from Ollama");
                    }
                    return response.getResponse();
                });
    }
}