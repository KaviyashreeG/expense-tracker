package com.expenser.demo.service;

import java.time.LocalDate;
import java.util.List;
import com.expenser.demo.dto.ExpenseDTO;
import com.expenser.demo.entity.Expense;

public interface ExpenseService {

    void addExpense(Long userId, ExpenseDTO dto);

    List<Expense> getUserExpenses(Long userId);

    List<Expense> getUserExpensesByDate(Long userId, LocalDate date);

    Double getTotalExpenseByDate(Long userId, LocalDate date);

    void updateExpense(Long expenseId, ExpenseDTO expenseDTO);
}
