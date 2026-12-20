package com.alignliving.alignliving.dto;

import java.util.List;

public class MatchSuggestionResponseDto {

    private Long userId;
    private String fullName;
    private Integer age;
    private String gender;
    private String preferredArea;
    private Double minBudget;
    private Double maxBudget;
    private Double compatibilityScore; // 0.0 to 100.0
    private List<String> matchingHighlights; // e.g., ["Same dietary preference", "Both non-smokers"]

    public MatchSuggestionResponseDto() {}

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPreferredArea() {
        return preferredArea;
    }

    public void setPreferredArea(String preferredArea) {
        this.preferredArea = preferredArea;
    }

    public Double getMaxBudget() {
        return maxBudget;
    }

    public void setMaxBudget(Double maxBudget) {
        this.maxBudget = maxBudget;
    }

    public Double getMinBudget() {
        return minBudget;
    }

    public void setMinBudget(Double minBudget) {
        this.minBudget = minBudget;
    }

    public Double getCompatibilityScore() {
        return compatibilityScore;
    }

    public void setCompatibilityScore(Double compatibilityScore) {
        this.compatibilityScore = compatibilityScore;
    }

    public List<String> getMatchingHighlights() {
        return matchingHighlights;
    }

    public void setMatchingHighlights(List<String> matchingHighlights) {
        this.matchingHighlights = matchingHighlights;
    }
}