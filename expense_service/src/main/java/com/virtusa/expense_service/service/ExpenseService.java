
package com.virtusa.expense_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virtusa.expense_service.repository.ExpenseRepository;
import com.virtusa.expense_service.client.NotificationClient;
import com.virtusa.expense_service.entity.Expense;
import com.virtusa.expense_service.dto.ExpenseRequest;
import com.virtusa.expense_service.dto.ExpenseResponse;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private NotificationClient notificationClient;

    public ExpenseResponse createExpense(ExpenseRequest request) {

        Expense expense = new Expense();

        expense.setUserId(request.getUserId());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());

        expenseRepository.save(expense);

        notificationClient.sendNotification("Expense Created Successfully");

        return new ExpenseResponse("Expense saved successfully");
    }

    public List<Expense> getExpensesByUser(Long userId) {
        return expenseRepository.findByUserId(userId);
    }
}