package com.mohit.aireview.controller;

import com.mohit.aireview.dto.ReviewRequest;
import com.mohit.aireview.dto.ReviewResponse;
import com.mohit.aireview.service.CodeReviewService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class CodeReviewController {

    private final CodeReviewService reviewService;

    public CodeReviewController(CodeReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/review")
    public Mono<ReviewResponse> review(@RequestBody ReviewRequest request) {
        return reviewService.review(request.getCode());
    }
}