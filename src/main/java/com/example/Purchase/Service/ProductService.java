package com.example.Purchase.Service;

import com.example.Purchase.Entity.Purchase.Product;
import com.example.Purchase.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> viewProduct() {
        return productRepository.findAll();
    }

    public Product viewOneProduct(Integer productId) {
        return productRepository.findById(productId).orElseThrow(null);
    }
}
