package com.ems.app.service;

import java.util.List;

import com.ems.app.dto.UpdateUserRolesRequestDto;
import com.ems.app.dto.UpdateUserStatusRequestDto;
import com.ems.app.dto.UserRequestDto;
import com.ems.app.dto.UserResponseDto;

public interface UserService {

	UserResponseDto createUser(UserRequestDto request);

	List<UserResponseDto> getAllUsers();

	UserResponseDto updateUserRoles(Long userId, UpdateUserRolesRequestDto request);

	UserResponseDto updateUserStatus(Long userId, UpdateUserStatusRequestDto request);
}
