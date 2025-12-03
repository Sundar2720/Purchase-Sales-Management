package com.example.Purchase.Controller;

import com.example.Purchase.Entity.Purchase.Stock;
import com.example.Purchase.Service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock")
public class StockController {
    @Autowired
    private StockService stockService;

//    @GetMapping("/{productId}")
//    public Stock getStock(@PathVariable Integer productId) {
//        return stockService.getStock(productId);
//    }
}
