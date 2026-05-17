package com.example.travelpay.application;

import com.example.travelpay.domain.entity.Events;
import com.example.travelpay.domain.entity.Expenses;
import com.example.travelpay.domain.entity.GroupMembers;
import com.example.travelpay.domain.entity.Groups;
import com.example.travelpay.domain.repository.EventRepository;
import com.example.travelpay.domain.repository.ExpenseRepository;
import com.example.travelpay.domain.repository.GroupMemberRepository;
import com.example.travelpay.domain.repository.GroupRepository;
import com.example.travelpay.domain.service.ExpenseDomainService;
import com.example.travelpay.domain.valueobject.SplitResult;
import com.example.travelpay.mapper.ExpenseMapper;
import com.example.travelpay.mapper.GroupMapper;
import com.example.travelpay.presentation.dto.ExpenseRequest;
import com.example.travelpay.presentation.dto.ExpenseResponse;
import com.example.travelpay.presentation.dto.MemberResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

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
        BigDecimal totalAmount = expense.getTotalAmount();
        Integer groupId = request.groupId();
        Integer eventId = request.eventId();

        Events event = eventRepository.findById(eventId).orElseThrow(() -> new EntityNotFoundException("イベントが見つかりません"));
        groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException("グループが見つかりません"));

        return new ExpenseResponse(groupId, eventId, expense.getExpenseId(), event.getEventName(), expense.getPayUserId(), expense.getType(), totalAmount);
    }

}