package com.ems.app.service;

import com.ems.app.dto.AuthRequestDto;
import com.ems.app.dto.AuthResponseDto;

public interface AuthService {

    AuthResponseDto login(AuthRequestDto request);
}
