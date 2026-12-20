package com.alignliving.alignliving.service.impl;

import com.alignliving.alignliving.dto.UserProfileRequestDto;
import com.alignliving.alignliving.dto.UserProfileResponseDto;
import com.alignliving.alignliving.entity.User;
import com.alignliving.alignliving.entity.UserProfile;
import com.alignliving.alignliving.exception.ResourceNotFoundException;
import com.alignliving.alignliving.repository.UserProfileRepository;
import com.alignliving.alignliving.repository.UserRepository;
import com.alignliving.alignliving.service.UserProfileService;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    public UserProfileServiceImpl(UserProfileRepository userProfileRepository,
                                  UserRepository userRepository) {
        this.userProfileRepository = userProfileRepository;
        this.userRepository = userRepository;
    }

    @Override
    public UserProfileResponseDto createOrUpdateProfile(Long userId, UserProfileRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElse(new UserProfile());

        profile.setUser(user);
        profile.setMinBudget(requestDto.getMinBudget());
        profile.setMaxBudget(requestDto.getMaxBudget());
        profile.setPreferredArea(requestDto.getPreferredArea());
        profile.setMoveInDate(requestDto.getMoveInDate());
        profile.setPreferredRoomType(requestDto.getPreferredRoomType());
        profile.setPreferredGender(requestDto.getPreferredGender());
        profile.setOccupation(requestDto.getOccupation());
        profile.setWorkMode(requestDto.getWorkMode());
        profile.setCleanlinessLevel(requestDto.getCleanlinessLevel());
        profile.setSleepSchedule(requestDto.getSleepSchedule());
        profile.setChorePreference(requestDto.getChorePreference());
        profile.setGuestPolicy(requestDto.getGuestPolicy());
        profile.setNoiseTolerance(requestDto.getNoiseTolerance());
        profile.setAcPreference(requestDto.getAcPreference());
        profile.setSharingPolicy(requestDto.getSharingPolicy());
        profile.setSocializingStyle(requestDto.getSocializingStyle());
        profile.setSmokingPreference(requestDto.getSmokingPreference());
        profile.setDrinkingPreference(requestDto.getDrinkingPreference());
        profile.setPartyPreference(requestDto.getPartyPreference());
        profile.setPetPreference(requestDto.getPetPreference());
        profile.setDietaryPreference(requestDto.getDietaryPreference());
        profile.setCookingPreference(requestDto.getCookingPreference());
        profile.setBio(requestDto.getBio());

        UserProfile savedProfile = userProfileRepository.save(profile);
        return mapToResponseDto(savedProfile);
    }

    @Override
    public UserProfileResponseDto getProfileByUserId(Long userId) {
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for user ID: " + userId));
        return mapToResponseDto(profile);
    }

    private UserProfileResponseDto mapToResponseDto(UserProfile profile) {
        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setId(profile.getId());
        dto.setUserId(profile.getUser().getId());
        dto.setMinBudget(profile.getMinBudget());
        dto.setMaxBudget(profile.getMaxBudget());
        dto.setPreferredArea(profile.getPreferredArea());
        dto.setMoveInDate(profile.getMoveInDate());
        dto.setPreferredRoomType(profile.getPreferredRoomType());
        dto.setPreferredGender(profile.getPreferredGender());
        dto.setOccupation(profile.getOccupation());
        dto.setWorkMode(profile.getWorkMode());
        dto.setCleanlinessLevel(profile.getCleanlinessLevel());
        dto.setSleepSchedule(profile.getSleepSchedule());
        dto.setChorePreference(profile.getChorePreference());
        dto.setGuestPolicy(profile.getGuestPolicy());
        dto.setNoiseTolerance(profile.getNoiseTolerance());
        dto.setAcPreference(profile.getAcPreference());
        dto.setSharingPolicy(profile.getSharingPolicy());
        dto.setSocializingStyle(profile.getSocializingStyle());
        dto.setSmokingPreference(profile.getSmokingPreference());
        dto.setDrinkingPreference(profile.getDrinkingPreference());
        dto.setPartyPreference(profile.getPartyPreference());
        dto.setPetPreference(profile.getPetPreference());
        dto.setDietaryPreference(profile.getDietaryPreference());
        dto.setCookingPreference(profile.getCookingPreference());
        dto.setBio(profile.getBio());
        return dto;
    }
}