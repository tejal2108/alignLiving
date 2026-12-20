package com.alignliving.alignliving.service.impl;

import com.alignliving.alignliving.dto.MatchRequestDto;
import com.alignliving.alignliving.dto.MatchRequestResponseDto;
import com.alignliving.alignliving.entity.MatchRequest;
import com.alignliving.alignliving.entity.User;
import com.alignliving.alignliving.entity.enums.MatchStatus;
import com.alignliving.alignliving.exception.ResourceNotFoundException;
import com.alignliving.alignliving.repository.MatchRequestRepository;
import com.alignliving.alignliving.repository.UserRepository;
import com.alignliving.alignliving.service.MatchRequestService;
import com.alignliving.alignliving.service.MatchingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatchRequestServiceImpl implements MatchRequestService {

    private final MatchRequestRepository matchRequestRepository;
    private final UserRepository userRepository;
    private final MatchingService matchingService;

    public MatchRequestServiceImpl(MatchRequestRepository matchRequestRepository,
                                   UserRepository userRepository,
                                   MatchingService matchingService) {
        this.matchRequestRepository = matchRequestRepository;
        this.userRepository = userRepository;
        this.matchingService = matchingService;
    }

    @Override
    public MatchRequestResponseDto sendRequest(MatchRequestDto requestDto) {
        Long senderId = requestDto.getSenderId();
        Long receiverId = requestDto.getReceiverId();

        if (senderId.equals(receiverId)) {
            throw new IllegalArgumentException("You cannot send a match request to yourself");
        }

        if (matchRequestRepository.existsBySenderIdAndReceiverId(senderId, receiverId)) {
            throw new IllegalArgumentException("Match request already sent to this user");
        }

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found with ID: " + senderId));
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new ResourceNotFoundException("Receiver not found with ID: " + receiverId));

        double score = matchingService.calculateCompatibilityScore(senderId, receiverId);

        MatchRequest matchRequest = new MatchRequest();
        matchRequest.setSender(sender);
        matchRequest.setReceiver(receiver);
        matchRequest.setCompatibilityScore(score);
        matchRequest.setStatus(MatchStatus.PENDING);

        MatchRequest saved = matchRequestRepository.save(matchRequest);
        return mapToResponseDto(saved);
    }

    @Override
    public MatchRequestResponseDto updateRequestStatus(Long requestId, MatchStatus status) {
        MatchRequest matchRequest = matchRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Match request not found with ID: " + requestId));

        matchRequest.setStatus(status);
        MatchRequest updated = matchRequestRepository.save(matchRequest);
        return mapToResponseDto(updated);
    }

    @Override
    public List<MatchRequestResponseDto> getReceivedPendingRequests(Long receiverId) {
        return matchRequestRepository.findByReceiverIdAndStatus(receiverId, MatchStatus.PENDING)
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MatchRequestResponseDto> getSentRequests(Long senderId) {
        return matchRequestRepository.findBySenderId(senderId)
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    private MatchRequestResponseDto mapToResponseDto(MatchRequest request) {
        MatchRequestResponseDto dto = new MatchRequestResponseDto();
        dto.setId(request.getId());
        dto.setSenderId(request.getSender().getId());
        dto.setSenderName(request.getSender().getFullName());
        dto.setReceiverId(request.getReceiver().getId());
        dto.setReceiverName(request.getReceiver().getFullName());
        dto.setCompatibilityScore(request.getCompatibilityScore());
        dto.setStatus(request.getStatus());
        dto.setCreatedAt(request.getCreatedAt());
        return dto;
    }
}