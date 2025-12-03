package com.example.Purchase.DTO.Purchase;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierProductDTO {
    private Integer sppId;
    private Integer supplierId;
    private Integer productId;
    private Double prefixPrice;

    public Integer getSppId() {
        return sppId;
    }

    public void setSppId(Integer sppId) {
        this.sppId = sppId;
    }

    public Integer getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Integer supplierId) {
        this.supplierId = supplierId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Double getPrefixPrice() {
        return prefixPrice;
    }

    public void setPrefixPrice(Double prefixPrice) {
        this.prefixPrice = prefixPrice;
    }
}
