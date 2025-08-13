package com.example.finance.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance.model.Expense;
import com.example.finance.service.FinanceService;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {
    private final FinanceService service;

    public FinanceController(FinanceService service) {
        this.service = service;
    }

    @PostMapping("/income")
    public void addIncome(@RequestParam double amount) {
        service.addIncome(amount);
    }

    @PostMapping("/expense")
    public void addExpense(@RequestParam double amount, @RequestParam String category) {
        service.addExpense(new Expense(amount, category, LocalDate.now()));
    }

    @GetMapping("/expenses")
    public List<Expense> getExpenses() {
        return service.getAllExpenses();
    }

    @GetMapping("/balance")
    public double getBalance() {
        return service.getBalance();
    }

    @GetMapping("/categories")
    public Map<String, Double> getCategoryTotals() {
        return service.getCategoryTotals();
    }

    @GetMapping("/summary")
    public Map<String, Double> getMonthlySummary(@RequestParam int month, @RequestParam int year) {
        return service.getMonthlySummary(month, year);
    }

    @GetMapping("/filter")
    public List<Expense> filterByDate(@RequestParam String start, @RequestParam String end) {
        return service.getTransactionsByDate(LocalDate.parse(start), LocalDate.parse(end));
    }
}
