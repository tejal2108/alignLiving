package com.alignliving.alignliving.service.impl;

import com.alignliving.alignliving.dto.MatchSuggestionResponseDto;
import com.alignliving.alignliving.entity.User;
import com.alignliving.alignliving.entity.UserProfile;
import com.alignliving.alignliving.entity.enums.PreferredGender;
import com.alignliving.alignliving.repository.UserProfileRepository;
import com.alignliving.alignliving.service.MatchingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class MatchingServiceImpl implements MatchingService {

    private final UserProfileRepository userProfileRepository;

    public MatchingServiceImpl(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    @Override
    public List<MatchSuggestionResponseDto> findMatchesForUser(Long userId) {
        UserProfile currentUserProfile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found for user ID: " + userId));

        List<UserProfile> allProfiles = userProfileRepository.findAll();
        List<MatchSuggestionResponseDto> suggestions = new ArrayList<>();

        for (UserProfile candidate : allProfiles) {
            // Skip self
            if (candidate.getUser().getId().equals(userId)) {
                continue;
            }

            // Basic filter: preferred gender
            if (!isGenderCompatible(currentUserProfile, candidate)) {
                continue;
            }

            // Basic filter: preferred area (if both specified)
            if (currentUserProfile.getPreferredArea() != null && candidate.getPreferredArea() != null
                    && !currentUserProfile.getPreferredArea().equalsIgnoreCase(candidate.getPreferredArea())) {
                continue;
            }

            List<String> highlights = new ArrayList<>();
            double score = computeScore(currentUserProfile, candidate, highlights);

            User candidateUser = candidate.getUser();
            MatchSuggestionResponseDto dto = new MatchSuggestionResponseDto();
            dto.setUserId(candidateUser.getId());
            dto.setFullName(candidateUser.getFullName());
            dto.setAge(candidateUser.getAge());
            dto.setGender(candidateUser.getGender());
            dto.setPreferredArea(candidate.getPreferredArea());
            dto.setMinBudget(candidate.getMinBudget());
            dto.setMaxBudget(candidate.getMaxBudget());
            dto.setCompatibilityScore(Math.round(score * 100.0) / 100.0);
            dto.setMatchingHighlights(highlights);

            suggestions.add(dto);
        }

        // Highest compatibility score first
        suggestions.sort(Comparator.comparingDouble(MatchSuggestionResponseDto::getCompatibilityScore).reversed());
        return suggestions;
    }

    @Override
    public double calculateCompatibilityScore(Long userId, Long candidateUserId) {
        UserProfile p1 = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found for user ID: " + userId));
        UserProfile p2 = userProfileRepository.findByUserId(candidateUserId)
                .orElseThrow(() -> new RuntimeException("Profile not found for user ID: " + candidateUserId));

        return Math.round(computeScore(p1, p2, new ArrayList<>()) * 100.0) / 100.0;
    }

    private boolean isGenderCompatible(UserProfile user, UserProfile candidate) {
        PreferredGender pref = user.getPreferredGender();
        if (pref == null || pref == PreferredGender.ANY) {
            return true;
        }
        String candidateGender = candidate.getUser().getGender();
        return candidateGender != null && candidateGender.equalsIgnoreCase(pref.name());
    }

    private double computeScore(UserProfile a, UserProfile b, List<String> highlights) {
        double score = 0.0;
        double maxPossible = 0.0;

        // 1. Budget overlap (Weight: 15)
        if (a.getMinBudget() != null && a.getMaxBudget() != null
                && b.getMinBudget() != null && b.getMaxBudget() != null) {
            maxPossible += 15;
            if (a.getMinBudget() <= b.getMaxBudget() && b.getMinBudget() <= a.getMaxBudget()) {
                score += 15;
                highlights.add("Overlapping budget range");
            }
        }

        // 2. Smoking (Weight: 15)
        if (a.getSmokingPreference() != null && b.getSmokingPreference() != null) {
            maxPossible += 15;
            if (a.getSmokingPreference() == b.getSmokingPreference()) {
                score += 15;
                highlights.add("Same smoking preference");
            }
        }

        // 3. Drinking (Weight: 10)
        if (a.getDrinkingPreference() != null && b.getDrinkingPreference() != null) {
            maxPossible += 10;
            if (a.getDrinkingPreference() == b.getDrinkingPreference()) {
                score += 10;
                highlights.add("Same drinking preference");
            }
        }

        // 4. Diet (Weight: 15)
        if (a.getDietaryPreference() != null && b.getDietaryPreference() != null) {
            maxPossible += 15;
            if (a.getDietaryPreference() == b.getDietaryPreference()) {
                score += 15;
                highlights.add("Same dietary preference");
            }
        }

        // 5. Sleep schedule (Weight: 10)
        if (a.getSleepSchedule() != null && b.getSleepSchedule() != null) {
            maxPossible += 10;
            if (a.getSleepSchedule() == b.getSleepSchedule()) {
                score += 10;
                highlights.add("Matching sleep schedule");
            }
        }

        // 6. Cleanliness level (Weight: 10)
        if (a.getCleanlinessLevel() != null && b.getCleanlinessLevel() != null) {
            maxPossible += 10;
            int diff = Math.abs(a.getCleanlinessLevel() - b.getCleanlinessLevel());
            if (diff == 0) {
                score += 10;
                highlights.add("Exact same cleanliness level");
            } else if (diff == 1) {
                score += 6;
            } else if (diff == 2) {
                score += 3;
            }
        }

        // 7. Party preference (Weight: 5)
        if (a.getPartyPreference() != null && b.getPartyPreference() != null) {
            maxPossible += 5;
            if (a.getPartyPreference() == b.getPartyPreference()) {
                score += 5;
                highlights.add("Same party preference");
            }
        }

        // 8. Guest policy (Weight: 5)
        if (a.getGuestPolicy() != null && b.getGuestPolicy() != null) {
            maxPossible += 5;
            if (a.getGuestPolicy() == b.getGuestPolicy()) {
                score += 5;
                highlights.add("Same guest policy");
            }
        }

        // 9. Noise tolerance (Weight: 5)
        if (a.getNoiseTolerance() != null && b.getNoiseTolerance() != null) {
            maxPossible += 5;
            if (a.getNoiseTolerance() == b.getNoiseTolerance()) {
                score += 5;
                highlights.add("Same noise tolerance");
            }
        }

        // 10. Chore preference (Weight: 5)
        if (a.getChorePreference() != null && b.getChorePreference() != null) {
            maxPossible += 5;
            if (a.getChorePreference() == b.getChorePreference()) {
                score += 5;
                highlights.add("Same chore preference");
            }
        }

        // 11. Sharing policy (Weight: 5)
        if (a.getSharingPolicy() != null && b.getSharingPolicy() != null) {
            maxPossible += 5;
            if (a.getSharingPolicy() == b.getSharingPolicy()) {
                score += 5;
                highlights.add("Same sharing policy");
            }
        }

        if (maxPossible == 0) {
            return 0.0;
        }
        return (score / maxPossible) * 100.0;
    }
}