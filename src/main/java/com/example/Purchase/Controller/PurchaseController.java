package com.example.Purchase.Controller;

import com.example.Purchase.DTO.Purchase.PurchaseDTO;
import com.example.Purchase.Entity.Purchase.Purchase;
import com.example.Purchase.Service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/create")
    public ResponseEntity<?> addPurchase(@RequestBody Purchase purchase) {
        return ResponseEntity.ok(purchaseService.createPurchase(purchase));
    }

    @GetMapping("/show")
    public List<PurchaseDTO> viewPurchase()
    {
        return purchaseService.viewPurchase();
    }

}
