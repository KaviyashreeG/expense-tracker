package com.expenser.demo.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expenser.demo.dto.ExpenseDTO;
import com.expenser.demo.entity.Expense;
import com.expenser.demo.entity.User;
import com.expenser.demo.repository.ExpenseRepository;
import com.expenser.demo.repository.UserRepository;
import com.expenser.demo.repository.CategoryRepository;
import com.expenser.demo.service.ExpenseService;
import com.expenser.demo.entity.Category;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void addExpense(Long userId, ExpenseDTO dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String categoryName = dto.getCategory().trim().toLowerCase();

        Category category = categoryRepository
                .findByNameIgnoreCase(categoryName)
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(categoryName);
                    return categoryRepository.save(newCategory);
                });

        Expense expense = new Expense();
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());
        expense.setUser(user);
        expense.setCategory(category);

        expenseRepository.save(expense);

        // ✅ Update user balance (deduct expense from balance)
        user.setBalance(user.getBalance() - dto.getAmount());
        userRepository.save(user);
    }

    @Override
    public List<Expense> getUserExpenses(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByUser(user);
    }

    @Override
    public List<Expense> getUserExpensesByDate(Long userId, LocalDate date) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByUserAndDate(user, date);
    }

    @Override
    public Double getTotalExpenseByDate(Long userId, LocalDate date) {
        Double total = expenseRepository.getTotalExpenseByDate(userId, date);
        return total != null ? total : 0.0;
    }
}
