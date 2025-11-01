package com.example.purchase.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.purchase.model.Purchase;
import com.example.purchase.repository.PurchaseRepository;
import java.util.List;

@Service
public class PurchaseService {
    @Autowired
    private PurchaseRepository repo;

    public Purchase savePurchase(Purchase p) {
        return repo.save(p);
    }

    public List<Purchase> getAll() {
        return repo.findAll();
    }
}
