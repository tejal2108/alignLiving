package com.alignliving.alignliving.controller;

import com.alignliving.alignliving.dto.MatchRequestDto;
import com.alignliving.alignliving.dto.MatchRequestResponseDto;
import com.alignliving.alignliving.entity.enums.MatchStatus;
import com.alignliving.alignliving.service.MatchRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/match-requests")
public class MatchRequestController {

    private final MatchRequestService matchRequestService;

    public MatchRequestController(MatchRequestService matchRequestService) {
        this.matchRequestService = matchRequestService;
    }

    @PostMapping
    public ResponseEntity<MatchRequestResponseDto> sendRequest(@Valid @RequestBody MatchRequestDto requestDto) {
        MatchRequestResponseDto response = matchRequestService.sendRequest(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{requestId}/status")
    public ResponseEntity<MatchRequestResponseDto> updateStatus(
            @PathVariable Long requestId,
            @RequestParam MatchStatus status) {
        return ResponseEntity.ok(matchRequestService.updateRequestStatus(requestId, status));
    }

    @GetMapping("/received/{receiverId}")
    public ResponseEntity<List<MatchRequestResponseDto>> getReceivedPendingRequests(@PathVariable Long receiverId) {
        return ResponseEntity.ok(matchRequestService.getReceivedPendingRequests(receiverId));
    }

    @GetMapping("/sent/{senderId}")
    public ResponseEntity<List<MatchRequestResponseDto>> getSentRequests(@PathVariable Long senderId) {
        return ResponseEntity.ok(matchRequestService.getSentRequests(senderId));
    }
}