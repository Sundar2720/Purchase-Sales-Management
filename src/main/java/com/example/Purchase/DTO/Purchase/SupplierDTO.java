package com.example.Purchase.DTO.Purchase;

import com.example.Purchase.Entity.Purchase.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierDTO {
    private Integer supplierId;
    private String name;
    private String phone;
    private String address;
    private Product.Status isActive;

    public Integer getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Integer supplierId) {
        this.supplierId = supplierId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Product.Status getIsActive() {
        return isActive;
    }

    public void setIsActive(Product.Status isActive) {
        this.isActive = isActive;
    }
}
