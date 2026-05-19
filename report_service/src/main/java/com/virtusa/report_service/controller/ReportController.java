package com.virtusa.report_service.controller;

import com.virtusa.report_service.dto.ReportResponse;
import com.virtusa.report_service.service.ReportServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportServiceImpl reportService;

    @GetMapping("/total/{userId}")
    public ReportResponse getTotalExpense(@PathVariable Long userId) {

        return reportService.getTotalExpense(userId);
    }
}