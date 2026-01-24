package com.expenser.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expenser.demo.dto.LoginRequestDTO;
import com.expenser.demo.dto.SignupRequestDTO;
import com.expenser.demo.dto.JwtResponse;
import com.expenser.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
public ResponseEntity<String> signup(@RequestBody SignupRequestDTO dto) {
    authService.signup(dto);
    return ResponseEntity.ok("Signup successful");
}


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequestDTO dto) {
        JwtResponse response = authService.login(dto);
        return ResponseEntity.ok(response);
    }
}
