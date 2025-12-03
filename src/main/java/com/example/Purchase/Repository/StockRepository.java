package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Purchase.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock,Integer> {
    Stock findByProduct_ProductId(Integer productId);
}
