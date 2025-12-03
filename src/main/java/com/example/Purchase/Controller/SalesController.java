package com.example.Purchase.Controller;

import com.example.Purchase.Entity.Sales.Sales;
import com.example.Purchase.Service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sales")
public class SalesController {

    @Autowired
    private SalesService salesService;

    @PostMapping("/create")
    public Sales createSales(@RequestBody Sales sales)
    {
        return salesService.createSales(sales);
    }

}
