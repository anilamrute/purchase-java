package com.example.purchase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.purchase.model.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {}
