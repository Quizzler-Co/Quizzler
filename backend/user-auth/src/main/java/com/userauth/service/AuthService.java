package com.userauth.service;

import com.userauth.domain.dtos.LoginRequest;
import com.userauth.domain.dtos.SignUpRequest;
import com.userauth.domain.dtos.UserDto;

public interface AuthService {

    String login(LoginRequest loginRequest);

    UserDto signUp(SignUpRequest signUpRequest);

}
