package com.mohit.aireview.dto;

import java.util.List;

public class ReviewResponse {

    private String summary;
    private String timeComplexity;
    private String spaceComplexity;
    private List<String> issues;
    private String optimizedCode;
    private String unitTests;

    public ReviewResponse() {
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getTimeComplexity() {
        return timeComplexity;
    }

    public void setTimeComplexity(String timeComplexity) {
        this.timeComplexity = timeComplexity;
    }

    public String getSpaceComplexity() {
        return spaceComplexity;
    }

    public void setSpaceComplexity(String spaceComplexity) {
        this.spaceComplexity = spaceComplexity;
    }

    public List<String> getIssues() {
        return issues;
    }

    public void setIssues(List<String> issues) {
        this.issues = issues;
    }

    public String getOptimizedCode() {
        return optimizedCode;
    }

    public void setOptimizedCode(String optimizedCode) {
        this.optimizedCode = optimizedCode;
    }

    public String getUnitTests() {
        return unitTests;
    }

    public void setUnitTests(String unitTests) {
        this.unitTests = unitTests;
    }
}