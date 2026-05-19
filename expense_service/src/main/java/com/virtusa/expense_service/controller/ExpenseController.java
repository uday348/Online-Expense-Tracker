
package com.virtusa.expense_service.controller;

import com.virtusa.expense_service.dto.ExpenseRequest;
import com.virtusa.expense_service.dto.ExpenseResponse;
import com.virtusa.expense_service.entity.Expense;
import com.virtusa.expense_service.service.ExpenseService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @Valid @RequestBody ExpenseRequest request) {

        return ResponseEntity.ok(expenseService.createExpense(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> getExpensesByUser(@PathVariable Long userId) {

        return ResponseEntity.ok(expenseService.getExpensesByUser(userId));
    }
}