package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.Events;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Events, Integer> {
    List<Events> findBygroupId(Integer groupId);

    Events findByeventId(Integer eventId);
}
