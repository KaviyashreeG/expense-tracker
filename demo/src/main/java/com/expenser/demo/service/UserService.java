package com.expenser.demo.service;

import com.expenser.demo.entity.User;

public interface UserService {
    User updateSalary(Long userId, Double salary);
    User getUserById(Long userId);
}
