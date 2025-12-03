package com.example.Purchase.Service;

import com.example.Purchase.Entity.Purchase.Supplier;
import com.example.Purchase.Repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    @Autowired
    private SupplierRepository supplierRepository;

    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public List<Supplier> viewSupllier() {
        return supplierRepository.findAll();
    }

    public Supplier viewOneSupplier(Integer supplierId) {
        return supplierRepository.findById(supplierId).orElseThrow(null);
    }
}
