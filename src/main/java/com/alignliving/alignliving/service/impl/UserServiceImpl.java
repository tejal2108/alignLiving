package com.alignliving.alignliving.service.impl;

import com.alignliving.alignliving.dto.UserRequestDto;
import com.alignliving.alignliving.dto.UserResponseDto;
import com.alignliving.alignliving.entity.User;
import com.alignliving.alignliving.exception.ResourceNotFoundException;
import com.alignliving.alignliving.repository.UserRepository;
import com.alignliving.alignliving.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDto registerUser(UserRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException("Email is already registered: " + requestDto.getEmail());
        }

        User user = new User();
        user.setFullName(requestDto.getFullName());
        user.setEmail(requestDto.getEmail());
        user.setPassword(requestDto.getPassword()); // We'll hash this with BCrypt when adding Spring Security
        user.setGender(requestDto.getGender());
        user.setAge(requestDto.getAge());
        user.setCity(requestDto.getCity());

        User savedUser = userRepository.save(user);
        return mapToResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return mapToResponseDto(user);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return mapToResponseDto(user);
    }

    private UserResponseDto mapToResponseDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setGender(user.getGender());
        dto.setAge(user.getAge());
        dto.setCity(user.getCity());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}