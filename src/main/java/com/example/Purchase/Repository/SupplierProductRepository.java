package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Purchase.SupplierProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierProductRepository extends JpaRepository<SupplierProduct,Integer> {
    SupplierProduct findBySupplierSupplierIdAndProductProductId(Integer supplierId, Integer productId);
}
