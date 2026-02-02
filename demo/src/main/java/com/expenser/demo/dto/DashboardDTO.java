package com.expenser.demo.dto;

public class DashboardDTO {
    private Double salary;
    private Double expenses;
    private Double balance;
    private Double savings;
    private boolean isPremium;

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    public Double getExpenses() { return expenses; }
    public void setExpenses(Double expenses) { this.expenses = expenses; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public Double getSavings() { return savings; }
    public void setSavings(Double savings) { this.savings = savings; }
    public boolean isPremium() { return isPremium; }
    public void setPremium(boolean premium) { isPremium = premium; }
}
