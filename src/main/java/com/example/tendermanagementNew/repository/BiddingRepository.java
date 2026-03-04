package com.example.tendermanagementNew.repository;

import com.example.tendermanagementNew.models.BiddingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BiddingRepository extends JpaRepository<BiddingModel , Integer> {
    List<BiddingModel> findByBidAmountGreaterThan(double bidAmount);
}
