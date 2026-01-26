package com.expenser.demo.service.impl;

import com.expenser.demo.entity.User;
import com.expenser.demo.exception.ResourceNotFoundException;
import com.expenser.demo.repository.UserRepository;
import com.expenser.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User updateSalary(Long userId, Double salary) {
        User user = getUserById(userId);
        Double oldSalary = user.getSalary() != null ? user.getSalary() : 0.0;
        Double salaryDiff = salary - oldSalary;

        user.setSalary(salary);
        // Also update the balance by the difference
        Double currentBalance = user.getBalance() != null ? user.getBalance() : 0.0;
        user.setBalance(currentBalance + salaryDiff);

        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }
}
