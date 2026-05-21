package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.*;
import com.example.travelpay.domain.valueobject.SplitResult;
import com.example.travelpay.presentation.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/settlement")
@RequiredArgsConstructor
public class SettlementController {
    private final SettlementApplicationService settlementApplicationService;
    private final ExpenseApplicationService expenseApplicationService;
    private final EventApplicationService eventApplicationService;
    private final GroupApplicationService groupApplicationService;
    private final GroupMemberApplicationService groupMemberApplicationService;

    @GetMapping("/form/{expenseId}")
    public String showRegisterPage(@PathVariable("expenseId") Integer expenseId, Model model) {
        ExpenseResponse expense = expenseApplicationService.getExpense(expenseId);
        EventResponse event = eventApplicationService.getMyEvent(expense.expense().getEventId());
        GroupResponse group = groupApplicationService.getMyGroup(event.event().getGroupId());
        List<GroupMemberResponse> groupMembers = groupMemberApplicationService.getGroupsMembers(group.group().getGroupId());
        GroupMemberResponse creditor = groupMemberApplicationService.getGroupsMember(group.group().getGroupId(), expense.expense().getCreditorId());
        SplitResult splitResult = settlementApplicationService.calculateInitialSplit(groupMembers.size(), expense.expense().getTotalAmount());

        model.addAttribute("group", group);
        model.addAttribute("event", event);
        model.addAttribute("groupMembers", groupMembers);
        model.addAttribute("expense", expense);
        model.addAttribute("creditor", creditor);
        model.addAttribute("splitResult", splitResult);

        return "settlement/settlement-register";
    }

    @PostMapping("/register")
    @ResponseBody
    public ResponseEntity<SettlementResponse> register(@RequestBody SettlementRequest request) {
        SettlementResponse response = settlementApplicationService.register(request);
        return ResponseEntity.ok(response);
    }

}