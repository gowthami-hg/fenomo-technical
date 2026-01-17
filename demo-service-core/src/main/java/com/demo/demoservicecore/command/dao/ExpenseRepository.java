package com.demo.demoservicecore.command.dao;

import com.demo.demoservicecore.command.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<Expense, UUID> {

    List<Expense> findByCategoryIgnoreCaseOrderByDateDesc(String category);

    List<Expense> findAllByOrderByDateDesc();
}
