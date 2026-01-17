package com.demo.demoservicecore.command.controller;

import com.demo.demoservicecore.command.entity.Expense;
import com.demo.demoservicecore.command.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping
    public Expense createExpense(@RequestBody ExpenseRequest request) {
        Expense expense = new Expense(
                request.id,
                request.amount,
                request.category,
                request.description,
                request.date
        );
        return service.createExpense(expense);
    }

    @GetMapping
    public List<Expense> getExpenses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String sort) {
        return service.getExpenses(category, sort);
    }

    static class ExpenseRequest {
        public UUID id;
        public BigDecimal amount;
        public String category;
        public String description;
        public LocalDate date;
    }
}
