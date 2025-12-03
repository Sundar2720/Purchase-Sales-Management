package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Sales.SalesItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesItemRepository extends JpaRepository<SalesItem,Integer> {
}
