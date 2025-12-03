package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Purchase.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase,Integer> {
    List<Purchase> findBySupplierSupplierId(Integer supplierId);
}
