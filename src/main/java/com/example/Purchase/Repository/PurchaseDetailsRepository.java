package com.example.Purchase.Repository;

import com.example.Purchase.Entity.Purchase.PurchaseDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseDetailsRepository extends JpaRepository<PurchaseDetails,Integer> {
}
