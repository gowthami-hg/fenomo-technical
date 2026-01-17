package com.demo.demoservicecore.command.service;

import com.demo.demoservicecore.command.dao.ExpenseRepository;
import com.demo.demoservicecore.command.entity.Expense;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Idempotent POST
    public Expense createExpense(Expense expense) {
        UUID id = expense.getId();

        return repository.findById(id)
                .orElseGet(() -> repository.save(expense));
    }

    public List<Expense> getExpenses(String category, String sort) {

        if (category != null && !category.isEmpty()) {
            return repository.findByCategoryIgnoreCaseOrderByDateDesc(category);
        }

        if ("date_desc".equals(sort)) {
            return repository.findAllByOrderByDateDesc();
        }

        return repository.findAll();
    }
}
