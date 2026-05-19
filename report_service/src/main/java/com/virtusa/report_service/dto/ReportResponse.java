package com.virtusa.report_service.dto;

public class ReportResponse {

    private Double totalExpense;

    public ReportResponse() {
    }

    public ReportResponse(Double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public Double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(Double totalExpense) {
        this.totalExpense = totalExpense;
    }
}