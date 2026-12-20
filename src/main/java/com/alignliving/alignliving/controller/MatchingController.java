package com.alignliving.alignliving.controller;

import com.alignliving.alignliving.dto.MatchSuggestionResponseDto;
import com.alignliving.alignliving.service.MatchingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchingController {

    private final MatchingService matchingService;

    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<MatchSuggestionResponseDto>> findMatches(@PathVariable Long userId) {
        return ResponseEntity.ok(matchingService.findMatchesForUser(userId));
    }

    @GetMapping("/score")
    public ResponseEntity<Double> getCompatibilityScore(
            @RequestParam Long userId,
            @RequestParam Long candidateUserId) {
        return ResponseEntity.ok(matchingService.calculateCompatibilityScore(userId, candidateUserId));
    }
}