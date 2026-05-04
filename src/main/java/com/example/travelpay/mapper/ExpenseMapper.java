package com.example.travelpay.mapper;

import com.example.travelpay.domain.entity.Expenses;
import com.example.travelpay.presentation.dto.ExpenseRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    Expenses toEntity(ExpenseRequest dto);
}
