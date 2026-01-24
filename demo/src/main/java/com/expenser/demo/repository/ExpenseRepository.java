package com.expenser.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.expenser.demo.entity.Expense;
import com.expenser.demo.entity.User;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // ✅ For expense listing
    List<Expense> findByUserId(Long userId);

    List<Expense> findByUser(User user);

    // ✅ Find expenses by user and date
    List<Expense> findByUserAndDate(User user, LocalDate date);

    // ✅ For dashboard total expense
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId")
    Double getTotalExpense(Long userId);

    // ✅ For dashboard total expense by date
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND e.date = :date")
    Double getTotalExpenseByDate(@Param("userId") Long userId, @Param("date") LocalDate date);

    // ✅ For dashboard donut chart
    @Query("""
        SELECT e.category.name, SUM(e.amount)
        FROM Expense e
        WHERE e.user.id = :userId
        GROUP BY e.category.name
    """)
    List<Object[]> getCategoryWiseExpense(Long userId);

    // ✅ For dashboard donut chart by date
    @Query("""
        SELECT e.category.name, SUM(e.amount)
        FROM Expense e
        WHERE e.user.id = :userId AND e.date = :date
        GROUP BY e.category.name
    """)
    List<Object[]> getCategoryWiseExpenseByDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
