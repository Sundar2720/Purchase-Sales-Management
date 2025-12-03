package com.example.Purchase.Entity.Sales;

import com.example.Purchase.Entity.Purchase.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer salesItemId;
    private Double quantity;
    private Double salePrice;
//    private Double purchasePriceAtTime;
    private Double amount;

    @ManyToOne
    private Sales sales;

    @ManyToOne
    private Product product;

    public Integer getSalesItemId() {
        return salesItemId;
    }

    public void setSalesItemId(Integer salesItemId) {
        this.salesItemId = salesItemId;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(Double salePrice) {
        this.salePrice = salePrice;
    }

//    public Double getPurchasePriceAtTime() {
//        return purchasePriceAtTime;
//    }
//
//    public void setPurchasePriceAtTime(Double purchasePriceAtTime) {
//        this.purchasePriceAtTime = purchasePriceAtTime;
//    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Sales getSales() {
        return sales;
    }

    public void setSales(Sales sales) {
        this.sales = sales;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
