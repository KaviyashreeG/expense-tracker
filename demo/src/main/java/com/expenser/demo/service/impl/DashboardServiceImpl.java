package com.expenser.demo.service.impl;



import com.expenser.demo.dto.DashboardDTO;
import com.expenser.demo.entity.User;
import com.expenser.demo.repository.ExpenseRepository;
import com.expenser.demo.repository.UserRepository;
import com.expenser.demo.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    @Override
    public DashboardDTO getDashboardData(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Double totalExpense = expenseRepository.getTotalExpense(userId);
        if (totalExpense == null) totalExpense = 0.0;

        DashboardDTO dto = new DashboardDTO();
        dto.setSalary(user.getSalary());
        dto.setExpenses(totalExpense);
        dto.setBalance(user.getBalance());
        dto.setSavings(user.getSalary() - totalExpense);
        dto.setPremium(user.isPremium());

        return dto;
    }

    @Override
    public Map<String, Double> getCategoryWiseExpense(Long userId) {

        List<Object[]> result = expenseRepository.getCategoryWiseExpense(userId);

        Map<String, Double> map = new HashMap<>();
        for (Object[] row : result) {
            String categoryName = row[0] != null ? (String) row[0] : "Other";
            map.put(categoryName, (Double) row[1]);
        }

        return map;
    }

    @Override
    public Map<String, Double> getCategoryWiseExpenseByDate(Long userId, java.time.LocalDate date) {

        List<Object[]> result = expenseRepository.getCategoryWiseExpenseByDate(userId, date);

        Map<String, Double> map = new HashMap<>();
        for (Object[] row : result) {
            String categoryName = row[0] != null ? (String) row[0] : "Other";
            map.put(categoryName, (Double) row[1]);
        }

        return map;
    }
}
