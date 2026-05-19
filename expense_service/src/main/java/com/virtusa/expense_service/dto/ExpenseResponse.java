package com.virtusa.expense_service.dto;

public class ExpenseResponse {

    private String message;

    public ExpenseResponse() {
    }

    public ExpenseResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}