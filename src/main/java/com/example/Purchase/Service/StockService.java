package com.example.Purchase.Service;

import com.example.Purchase.Entity.Purchase.Product;
import com.example.Purchase.Entity.Purchase.PurchaseDetails;
import com.example.Purchase.Entity.Purchase.Stock;
import com.example.Purchase.Repository.ProductRepository;
import com.example.Purchase.Repository.PurchaseDetailsRepository;
import com.example.Purchase.Repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StockService {
    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PurchaseDetailsRepository purchaseDetailsRepository;

//    public Stock updateStock(Integer productId, Integer purchasedQty) {
//
//
//        Product product = productRepository.findById(productId)
//                .orElseThrow(() -> new RuntimeException("Product Not Found"));
//
//        // Check existing stock for product
//        Stock stock = stockRepository.findByProduct_ProductId(productId);
//
//        // If stock exists → update
//        if (stock != null) {
//            stock.setCurrentStock(stock.getAvailableQty() + qty);
//            stock.setLastPurchasePrice(purchasePrice);
//            stock.setLastUpdated(LocalDate.now());
//            return stockRepository.save(stock);
//        }
//
//        // If first time stock entry → create
//        Stock newStock = new Stock();
//        newStock.setProduct(product);
//        newStock.setAvailableQty(qty);
//        newStock.setLastPurchasePrice(purchasePrice);
//        newStock.setLastUpdated(LocalDate.now());

//        return stockRepository.save(newStock);

}
