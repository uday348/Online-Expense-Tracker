package com.virtusa.report_service.client;

import com.virtusa.report_service.dto.ExpenseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "EXPENSE-SERVICE")
public interface ExpenseClient {

    @GetMapping("/expenses/user/{userId}")
    List<ExpenseDTO> getExpensesByUser(@PathVariable("userId") Long userId);
}