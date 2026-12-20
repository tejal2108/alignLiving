package com.alignliving.alignliving.service;

import com.alignliving.alignliving.dto.UserProfileRequestDto;
import com.alignliving.alignliving.dto.UserProfileResponseDto;

public interface UserProfileService {

    UserProfileResponseDto createOrUpdateProfile(Long userId, UserProfileRequestDto requestDto);

    UserProfileResponseDto getProfileByUserId(Long userId);
}