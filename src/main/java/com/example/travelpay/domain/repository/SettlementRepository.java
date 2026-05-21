package com.example.travelpay.domain.repository;

import com.example.travelpay.domain.entity.Settlements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SettlementRepository extends JpaRepository<Settlements, Integer> {

}
