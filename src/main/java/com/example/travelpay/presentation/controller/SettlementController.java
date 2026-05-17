package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.SettlementApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/settlement")
@RequiredArgsConstructor
public class SettlementController {
    private final SettlementApplicationService settlementApplicationService;

    @GetMapping("/page")
    public String showPage() {
        return "settlement/settlement-register";
    }

//    @PostMapping("/register")
//    @ResponseBody
//    public ResponseEntity<ExpenseResponse> settlementRegister(@RequestBody ExpenseRequest request) {
//        ExpenseResponse response = settlementApplicationService.register(request);
//        return ResponseEntity.ok(response);
//    }

//    @PostMapping("/Validation")
//    public ResponseEntity<SettlementResponse> settlementValidation(@RequestBody SettlementRequest request) {
//        SettlementResponse response = settlementApplicationService.validation(request);
//        return ResponseEntity.ok(response);
//    }
}