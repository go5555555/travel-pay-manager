package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.ExpenseApplicationService;
import com.example.travelpay.application.GroupApplicationService;
import com.example.travelpay.presentation.dto.ExpenseRequest;
import com.example.travelpay.presentation.dto.ExpenseResponse;
import com.example.travelpay.presentation.dto.GroupRequest;
import com.example.travelpay.presentation.dto.GroupResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/group")
@RequiredArgsConstructor
public class GroupController {
    private final GroupApplicationService groupApplicationService;

    @GetMapping("/page")
    public String showPage() {
        return "group/group";
    }

    @PostMapping("/all")
    public ResponseEntity<List<GroupResponse>> findAll(@RequestBody GroupRequest request) {
        // 1. request.getUserId() を使ってサービス経由でDB検索
        List<GroupResponse> groups = groupApplicationService.getMyGroups(request);

        // 2. 所属グループ一覧を返す
        return ResponseEntity.ok(groups);
    }
}
