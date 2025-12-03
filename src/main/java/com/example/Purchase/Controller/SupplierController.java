package com.example.Purchase.Controller;

import com.example.Purchase.Entity.Purchase.Supplier;
import com.example.Purchase.Service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping("/create")
    public Supplier addSupplier(@RequestBody Supplier supplier)
    {
        return supplierService.addSupplier(supplier);
    }

    @GetMapping("/show")
    public List<Supplier> viewSupplier()
    {
        return supplierService.viewSupllier();
    }

    @GetMapping("/show/{supplierId}")
    public Supplier viewOneSupplier(@PathVariable Integer supplierId)
    {
        return supplierService.viewOneSupplier(supplierId);
    }


}
