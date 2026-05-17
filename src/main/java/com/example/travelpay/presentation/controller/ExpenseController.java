package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.EventApplicationService;
import com.example.travelpay.application.ExpenseApplicationService;
import com.example.travelpay.application.GroupApplicationService;
import com.example.travelpay.application.GroupMemberApplicationService;
import com.example.travelpay.presentation.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/expense")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseApplicationService expenseApplicationService;
    private final GroupApplicationService groupApplicationService;
    private final GroupMemberApplicationService groupMemberApplicationService;
    private final EventApplicationService eventApplicationService;

    @GetMapping("/form/{groupId}/{eventId}")
    public String showRegisterPage(@PathVariable("groupId") Integer groupId,@PathVariable("eventId") Integer eventId, Model model) {
        GroupResponse group = groupApplicationService.getMyGroup(groupId);
        List<GroupMemberResponse>groupMembers = groupMemberApplicationService.getGroupsMembers(groupId);
        EventResponse event = eventApplicationService.getMyEvent(eventId);
        model.addAttribute("group",group);
        model.addAttribute("groupMembers",groupMembers);
        model.addAttribute("event", event);
        return "expense/expense-register";
    }

    @PostMapping("/register")
    @ResponseBody
    public ResponseEntity<ExpenseResponse> expenseRegister(@RequestBody ExpenseRequest request) {
        ExpenseResponse response = expenseApplicationService.register(request);
        return ResponseEntity.ok(response);
    }
}
