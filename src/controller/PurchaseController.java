package com.example.purchase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.purchase.model.Purchase;
import com.example.purchase.service.PurchaseService;
import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService service;

    @PostMapping
    public Purchase addPurchase(@RequestBody Purchase purchase) {
        return service.savePurchase(purchase);
    }

    @GetMapping
    public List<Purchase> getAll() {
        return service.getAll();
    }
}
