package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Purchase.SupplierBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierBalanceRepository extends JpaRepository<SupplierBalance,Integer> {
    Optional<SupplierBalance> findBySupplier_SupplierId(Integer supplierId);
}
