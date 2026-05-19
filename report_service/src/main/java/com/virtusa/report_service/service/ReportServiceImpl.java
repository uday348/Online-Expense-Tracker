package com.virtusa.report_service.service;

import com.virtusa.report_service.client.ExpenseClient;
import com.virtusa.report_service.dto.ExpenseDTO;
import com.virtusa.report_service.dto.ReportResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ExpenseClient expenseClient;

    @Override
    @CircuitBreaker(name = "expenseService", fallbackMethod = "fallbackTotalExpense")
    public ReportResponse getTotalExpense(Long userId) {

        List<ExpenseDTO> expenses = expenseClient.getExpensesByUser(userId);

        double total = 0;

        for (ExpenseDTO expense : expenses) {
            total += expense.getAmount();
        }

        return new ReportResponse(total);
    }

    // Fallback method when Expense Service fails
    public ReportResponse fallbackTotalExpense(Long userId, Throwable ex) {

        System.out.println("Expense Service is DOWN. Fallback method executed.");

        return new ReportResponse(0.0);
    }
}