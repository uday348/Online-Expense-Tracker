package com.virtusa.report_service.service;

import com.virtusa.report_service.dto.ReportResponse;

public interface ReportService {

    ReportResponse getTotalExpense(Long userId);

}