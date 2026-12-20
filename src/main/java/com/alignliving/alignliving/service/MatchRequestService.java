package com.alignliving.alignliving.service;

import com.alignliving.alignliving.dto.MatchRequestDto;
import com.alignliving.alignliving.dto.MatchRequestResponseDto;
import com.alignliving.alignliving.entity.enums.MatchStatus;
import java.util.List;

public interface MatchRequestService {

    MatchRequestResponseDto sendRequest(MatchRequestDto requestDto);

    MatchRequestResponseDto updateRequestStatus(Long requestId, MatchStatus status);

    List<MatchRequestResponseDto> getReceivedPendingRequests(Long receiverId);

    List<MatchRequestResponseDto> getSentRequests(Long senderId);
}