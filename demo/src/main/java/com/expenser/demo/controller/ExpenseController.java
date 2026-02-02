package com.expenser.demo.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expenser.demo.dto.ExpenseDTO;
import com.expenser.demo.entity.Expense;
import com.expenser.demo.service.ExpenseService;
import com.expenser.demo.service.DashboardService;

@RestController
@RequestMapping("/api/expense")

public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private DashboardService dashboardService;

    // ✅ Add expense
    @PostMapping("/{userId}")
    public ResponseEntity<String> addExpense(
            @PathVariable Long userId,
            @RequestBody ExpenseDTO dto) {

        expenseService.addExpense(userId, dto);
        return ResponseEntity.ok("Expense added");
    }

    // ✅ Get all expenses of user (for amount page / calendar)
    @GetMapping("/{userId}")
    public ResponseEntity<List<Expense>> getUserExpenses(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                expenseService.getUserExpenses(userId)
        );
    }

    // ✅ Get expenses by date
    @GetMapping("/{userId}/date/{date}")
    public ResponseEntity<List<Expense>> getUserExpensesByDate(
            @PathVariable Long userId,
            @PathVariable String date) {

        LocalDate localDate = LocalDate.parse(date);
        return ResponseEntity.ok(
                expenseService.getUserExpensesByDate(userId, localDate)
        );
    }

    // ✅ Get category breakdown by date
    @GetMapping("/{userId}/category-by-date/{date}")
    public ResponseEntity<Map<String, Object>> getCategoryExpenseByDate(
            @PathVariable Long userId,
            @PathVariable String date) {

        LocalDate localDate = LocalDate.parse(date);
        
        // Use DashboardService to get the breakdown
        Map<String, Double> categoryData = dashboardService.getCategoryWiseExpenseByDate(userId, localDate);
        Double totalExpense = categoryData.values().stream().mapToDouble(Double::doubleValue).sum();

        Map<String, Object> result = new HashMap<>();
        result.put("totalExpense", totalExpense);
        result.put("categoryData", categoryData);

        return ResponseEntity.ok(result);
    }

    // ✅ Update expense
    @org.springframework.web.bind.annotation.PutMapping("/{expenseId}")
    public ResponseEntity<String> updateExpense(
            @PathVariable Long expenseId,
            @RequestBody ExpenseDTO dto) {
        
        expenseService.updateExpense(expenseId, dto);
        return ResponseEntity.ok("Expense updated successfully");
    }
}
