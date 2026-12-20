package com.alignliving.alignliving.repository;

import com.alignliving.alignliving.entity.MatchRequest;
import com.alignliving.alignliving.entity.enums.MatchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MatchRequestRepository extends JpaRepository<MatchRequest, Long> {

    List<MatchRequest> findByReceiverIdAndStatus(Long receiverId, MatchStatus status);

    List<MatchRequest> findBySenderId(Long senderId);

    Optional<MatchRequest> findBySenderIdAndReceiverId(Long senderId, Long receiverId);

    boolean existsBySenderIdAndReceiverId(Long senderId, Long receiverId);
}