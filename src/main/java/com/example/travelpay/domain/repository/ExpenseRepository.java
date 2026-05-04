package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.Expenses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expenses, Integer> {

}
