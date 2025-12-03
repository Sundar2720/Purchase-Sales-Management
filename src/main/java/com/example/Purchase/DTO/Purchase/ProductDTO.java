package com.example.Purchase.DTO.Purchase;

import com.example.Purchase.Entity.Purchase.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Integer productId;
    private String productName;
    private Product.UnitType unitType;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Product.UnitType getUnitType() {
        return unitType;
    }

    public void setUnitType(Product.UnitType unitType) {
        this.unitType = unitType;
    }
}
