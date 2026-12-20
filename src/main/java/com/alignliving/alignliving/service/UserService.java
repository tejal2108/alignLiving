package com.alignliving.alignliving.service;

import com.alignliving.alignliving.dto.UserRequestDto;
import com.alignliving.alignliving.dto.UserResponseDto;

public interface UserService {

    UserResponseDto registerUser(UserRequestDto requestDto);

    UserResponseDto getUserById(Long id);

    UserResponseDto getUserByEmail(String email);
}