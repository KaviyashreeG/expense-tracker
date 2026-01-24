package com.expenser.demo.service;

import com.expenser.demo.dto.LoginRequestDTO;
import com.expenser.demo.dto.SignupRequestDTO;
import com.expenser.demo.dto.JwtResponse;

public interface AuthService {

    void signup(SignupRequestDTO dto);
    JwtResponse login(LoginRequestDTO dto);
}
