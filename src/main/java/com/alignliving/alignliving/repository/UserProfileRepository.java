package com.alignliving.alignliving.repository;

import com.alignliving.alignliving.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByUserId(Long userId);

    List<UserProfile> findByPreferredAreaIgnoreCase(String preferredArea);
}