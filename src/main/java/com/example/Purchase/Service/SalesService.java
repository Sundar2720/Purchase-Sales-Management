package com.example.Purchase.Service;

import com.example.Purchase.Entity.Purchase.Product;
import com.example.Purchase.Entity.Purchase.PurchaseDetails;
import com.example.Purchase.Entity.Sales.Sales;
import com.example.Purchase.Entity.Sales.SalesItem;
import com.example.Purchase.Repository.CustomerRepository;
import com.example.Purchase.Repository.ProductRepository;
import com.example.Purchase.Repository.SalesItemRepository;
import com.example.Purchase.Repository.SalesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalesService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SalesRepository salesRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SalesItemRepository salesItemRepository;


    public Sales createSales(Sales sales) {

        Sales sale = new Sales();
        for (SalesItem item : sales.getItems()) {

            Product product = productRepository
                    .findById(item.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found!"));

            // ❗ Check Available Stock
            if (product.getCurrentStock() < item.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for product: " + product.getProductName()
                );
            }


            double salesTotal = sales.getItems()
                    .stream()
                    .mapToDouble(SalesItem::getAmount)
                    .sum();
            sale.setTotalAmount(salesTotal);
            sale.setTotalAmount(sales.getTotalAmount());
            sale = salesRepository.save(sale);


            // ✅ Auto Reduce Stock
            product.setCurrentStock(product.getCurrentStock() - item.getQuantity());
            productRepository.save(product);

            // Save Sales Details
            SalesItem details = new SalesItem();
            details.setProduct(product);
            details.setQuantity(item.getQuantity());
            details.setSalePrice(item.getSalePrice());
            details.setAmount(item.getQuantity()*item.getSalePrice());
            details.setSales(sale);

            salesItemRepository.save(details);
        }

        return sale;
    }
}

