package com.example.travelpay.application;

import com.example.travelpay.domain.entity.*;
import com.example.travelpay.domain.repository.EventRepository;
import com.example.travelpay.domain.repository.ExpenseRepository;
import com.example.travelpay.domain.repository.GroupRepository;
import com.example.travelpay.mapper.ExpenseMapper;
import com.example.travelpay.presentation.dto.ExpenseRequest;
import com.example.travelpay.presentation.dto.ExpenseResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExpenseApplicationService {

    private final ExpenseRepository expenseRepository;
    private final EventRepository eventRepository;
    private final GroupRepository groupRepository;
    private final ExpenseMapper expenseMapper;

    @Transactional
    public ExpenseResponse register(ExpenseRequest request) {
        Expenses entity = expenseMapper.toEntity(request);
        Expenses expense = expenseRepository.save(entity);

        eventRepository.findById(request.eventId()).orElseThrow(() -> new EntityNotFoundException("イベントが見つかりません"));
        groupRepository.findById(request.groupId()).orElseThrow(() -> new EntityNotFoundException("グループが見つかりません"));

        return new ExpenseResponse(expense);
    }

    @Transactional
    public ExpenseResponse getExpense(Integer expenseId) {
        Expenses expense = expenseRepository.findById(expenseId).orElseThrow();
        return new ExpenseResponse(expense);
    }

}