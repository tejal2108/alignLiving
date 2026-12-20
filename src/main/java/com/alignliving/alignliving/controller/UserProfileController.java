package com.alignliving.alignliving.controller;

import com.alignliving.alignliving.dto.UserProfileRequestDto;
import com.alignliving.alignliving.dto.UserProfileResponseDto;
import com.alignliving.alignliving.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<UserProfileResponseDto> createOrUpdateProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserProfileRequestDto requestDto) {
        return ResponseEntity.ok(userProfileService.createOrUpdateProfile(userId, requestDto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileResponseDto> getProfileByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(userProfileService.getProfileByUserId(userId));
    }
}