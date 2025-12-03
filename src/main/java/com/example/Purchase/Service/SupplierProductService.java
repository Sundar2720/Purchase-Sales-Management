package com.example.Purchase.Service;

import com.example.Purchase.Entity.Purchase.Product;
import com.example.Purchase.Entity.Purchase.Supplier;
import com.example.Purchase.Entity.Purchase.SupplierProduct;
import com.example.Purchase.Repository.ProductRepository;
import com.example.Purchase.Repository.SupplierProductRepository;
import com.example.Purchase.Repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SupplierProductService {
    @Autowired
    private SupplierProductRepository supplierProductRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ProductRepository productRepository;


    public SupplierProduct updateOrCreate(Integer supplierId,
                                          Integer productId,
                                          Double purchasePrice) {

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check existing SupplierProduct
        SupplierProduct existing = supplierProductRepository
                .findBySupplierSupplierIdAndProductProductId(supplierId, productId);

        if (existing != null) {
            // Update only prefixPrice + timestamp
            existing.setPrefixPrice(purchasePrice);
            existing.setLastUpdated(LocalDateTime.now());
            return supplierProductRepository.save(existing);
        }

        // Create new SupplierProduct
        SupplierProduct sp = new SupplierProduct();
        sp.setSupplier(supplier);
        sp.setProduct(product);
        sp.setPrefixPrice(purchasePrice);
        sp.setLastUpdated(LocalDateTime.now());

        return supplierProductRepository.save(sp);
    }
}
