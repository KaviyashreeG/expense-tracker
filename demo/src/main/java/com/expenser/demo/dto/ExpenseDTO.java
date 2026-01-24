package com.expenser.demo.dto;

import java.time.LocalDate;

public class ExpenseDTO {

    private String category;   // category name
    private Double amount;
    //private String description;
    private LocalDate date;
    private Long userId;

    public ExpenseDTO() {}

    public ExpenseDTO(String category, Double amount, String description, LocalDate date, Long userId) {
        this.category = category;
        this.amount = amount;
        //this.description = description;
        this.date = date;
        this.userId = userId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    // public String getDescription() {
    //     return description;
    // }

    // public void setDescription(String description) {
    //     this.description = description;
    // }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
