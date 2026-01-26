package com.expenser.demo.controller;

import com.expenser.demo.dto.SalaryUpdateRequest;
import com.expenser.demo.entity.User;
import com.expenser.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PutMapping("/{userId}/salary")
    public User updateSalary(@PathVariable Long userId, @RequestBody SalaryUpdateRequest request) {
        return userService.updateSalary(userId, request.getSalary());
    }

    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        return userService.getUserById(userId);
    }
}
