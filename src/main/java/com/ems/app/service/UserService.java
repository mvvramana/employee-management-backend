package com.ems.app.service;

import com.ems.app.dto.UserRequestDto;
import com.ems.app.dto.UserResponseDto;

public interface UserService {

    UserResponseDto createUser(UserRequestDto request);
}
