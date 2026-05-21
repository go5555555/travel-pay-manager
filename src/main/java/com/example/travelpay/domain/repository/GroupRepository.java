package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Groups, Integer> {

    List<Groups> findByGroupIdIn(List<Integer> groupIds);
}
