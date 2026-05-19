
package com.virtusa.expense_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.virtusa.expense_service.entity.Expense;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

    List<Expense> findByUserId(Long userId);

}