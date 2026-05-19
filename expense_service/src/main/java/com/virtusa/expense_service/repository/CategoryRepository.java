
package com.virtusa.expense_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.virtusa.expense_service.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}