package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Sales.Sales;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesRepository extends JpaRepository<Sales,Integer> {
}
