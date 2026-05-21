package com.example.travelpay.presentation.controller;

import com.example.travelpay.application.EventApplicationService;
import com.example.travelpay.application.GroupApplicationService;
import com.example.travelpay.presentation.dto.EventResponse;
import com.example.travelpay.presentation.dto.GroupResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/event")
@RequiredArgsConstructor
public class EventController {
    private final GroupApplicationService groupApplicationService;
    private final EventApplicationService eventApplicationService;

    @GetMapping("/page/{groupId}")
    public String showPage(@PathVariable("groupId") Integer groupId, Model model) {
        GroupResponse group = groupApplicationService.getMyGroup(groupId);
        List<EventResponse> events = eventApplicationService.getMyEvents(groupId);
        model.addAttribute("group", group);
        model.addAttribute("events", events);
        return "event/event";
    }
}
