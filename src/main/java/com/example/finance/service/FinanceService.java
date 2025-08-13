package com.example.finance.service;

import com.example.finance.model.Expense;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FinanceService {
    private final List<Expense> expenses = new ArrayList<>();
    private double balance = 0;

    public void addIncome(double amount) {
        balance += amount;
        expenses.add(new Expense(amount, "Income", LocalDate.now()));
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        balance -= expense.getAmount();
    }

    public List<Expense> getAllExpenses() {
        return expenses;
    }

    public double getBalance() {
        return balance;
    }

    public double getTotalExpenses() {
        return expenses.stream()
                .filter(e -> !e.getCategory().equals("Income"))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public Map<String, Double> getCategoryTotals() {
        return expenses.stream()
                .collect(Collectors.groupingBy(Expense::getCategory, Collectors.summingDouble(Expense::getAmount)));
    }

    public List<Expense> getTransactionsByDate(LocalDate start, LocalDate end) {
        return expenses.stream()
                .filter(e -> !e.getDate().isBefore(start) && !e.getDate().isAfter(end))
                .collect(Collectors.toList());
    }

    public Map<String, Double> getMonthlySummary(int month, int year) {
        double totalIncome = expenses.stream()
                .filter(e -> e.getDate().getMonthValue() == month && e.getDate().getYear() == year)
                .filter(e -> e.getCategory().equals("Income"))
                .mapToDouble(Expense::getAmount).sum();

        double totalExpense = expenses.stream()
                .filter(e -> e.getDate().getMonthValue() == month && e.getDate().getYear() == year)
                .filter(e -> !e.getCategory().equals("Income"))
                .mapToDouble(Expense::getAmount).sum();

        Map<String, Double> summary = new HashMap<>();
        summary.put("income", totalIncome);
        summary.put("expenses", totalExpense);
        summary.put("netBalance", totalIncome - totalExpense);

        return summary;
    }
}
