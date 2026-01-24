package com.expenser.demo.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.expenser.demo.dto.LoginRequestDTO;
import com.expenser.demo.dto.SignupRequestDTO;
import com.expenser.demo.dto.JwtResponse;
import com.expenser.demo.entity.User;
import com.expenser.demo.exception.EmailAlreadyExistsException;
import com.expenser.demo.exception.InvalidCredentialsException;
import com.expenser.demo.repository.UserRepository;
import com.expenser.demo.security.JwtUtil;
import com.expenser.demo.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;
@Override
public void signup(SignupRequestDTO dto) {

    if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
        throw new EmailAlreadyExistsException("Email already exists");
    }

    User user = new User();
    user.setName(dto.getName());
    user.setEmail(dto.getEmail());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setSalary(dto.getSalary());
    user.setBalance(dto.getSalary());

    userRepository.save(user);
}

    @Override
    public JwtResponse login(LoginRequestDTO dto) {
        
        System.out.println("LOGIN EMAIL  : " + dto.getEmail());
        System.out.println("LOGIN PASSWORD : " + dto.getPassword());

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() ->
                    new InvalidCredentialsException("Invalid email"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new JwtResponse(token, user.getId(), user.getName(), user.getEmail());
    }

}
