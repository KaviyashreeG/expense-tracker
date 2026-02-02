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

    @Override
    public void updateExpense(Long expenseId, ExpenseDTO dto) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        User user = expense.getUser();
        Double oldAmount = expense.getAmount();
        Double newAmount = dto.getAmount();

        // 1. Revert old amount from user balance
        user.setBalance(user.getBalance() + oldAmount);

        // 2. Update Expense details
        expense.setAmount(newAmount);
        expense.setDate(dto.getDate());
        
        // Update Category if changed
        String categoryName = dto.getCategory().trim().toLowerCase();
        if (!expense.getCategory().getName().equalsIgnoreCase(categoryName)) {
             Category category = categoryRepository
                .findByNameIgnoreCase(categoryName)
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(categoryName);
                    return categoryRepository.save(newCategory);
                });
             expense.setCategory(category);
        }

        expenseRepository.save(expense);

        // 3. Deduct new amount from user balance
        user.setBalance(user.getBalance() - newAmount);
        userRepository.save(user);
    }
}
