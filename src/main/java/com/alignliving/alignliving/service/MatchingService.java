package com.alignliving.alignliving.service;

import com.alignliving.alignliving.dto.MatchSuggestionResponseDto;
import java.util.List;

public interface MatchingService {

    List<MatchSuggestionResponseDto> findMatchesForUser(Long userId);

    double calculateCompatibilityScore(Long userId, Long candidateUserId);
}