package com.example.travelpay.application;

import com.example.travelpay.domain.entity.Events;
import com.example.travelpay.domain.repository.EventRepository;
import com.example.travelpay.presentation.dto.EventResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventApplicationService {

    private final EventRepository eventRepository;

    @Transactional
    public List<EventResponse> getMyEvents(Integer groupId) {
        List<Events> events = eventRepository.findBygroupId(groupId);

        return events.stream().map(event -> new EventResponse(event)).toList();
    }

    @Transactional
    public EventResponse getMyEvent(Integer eventId) {
        Events event = eventRepository.findByeventId(eventId);

        return new EventResponse(event);
    }

}