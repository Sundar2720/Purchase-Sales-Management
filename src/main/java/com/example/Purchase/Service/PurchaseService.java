package com.example.Purchase.Service;

import com.example.Purchase.DTO.Purchase.PurchaseDTO;
import com.example.Purchase.DTO.Purchase.PurchaseDetailsDTO;
import com.example.Purchase.DTO.Purchase.SupplierDTO;
import com.example.Purchase.Entity.Purchase.*;
import com.example.Purchase.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PurchaseDetailsRepository purchaseDetailsRepository;

    @Autowired
    private SupplierBalanceRepository supplierBalanceRepository;

    @Autowired
    private SupplierProductRepository supplierProductRepository;

    @Autowired
    private SupplierProductService supplierProductService;

    public String createPurchase(Purchase purchase) {
        // 1. Validate Supplier
        Supplier supplier = supplierRepository.findById(purchase.getSupplier().getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        // 2. Create Purchase
        purchase.setSupplier(supplier);

        // Set purchase reference for details
        purchase.getItems().forEach(detail -> {
            Product product = productRepository.findById(detail.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));


            detail.setTotalAmount(detail.getRate()*detail.getQuantity());
            detail.setPurchase(purchase);
            detail.setProduct(product);
        });

        double purchaseTotal = purchase.getItems()
                .stream()
                .mapToDouble(PurchaseDetails::getTotalAmount)
                .sum();
        purchase.setTotalAmount(purchaseTotal);
        purchaseRepository.save(purchase);

        // 4. Auto-Update Product Stock
        for (PurchaseDetails detail : purchase.getItems()) {

            Product product = detail.getProduct();

            // Increase stock
            Double newStock = product.getCurrentStock() + detail.getQuantity();
            product.setCurrentStock(newStock);

            productRepository.save(product);
        }

        // 3. Update Supplier Balance
        SupplierBalance balance = supplierBalanceRepository
                .findBySupplier_SupplierId(supplier.getSupplierId())
                .orElse(new SupplierBalance(supplier, 0.0));

        double newBalance = balance.getCurrentBalance() - purchase.getTotalAmount()+purchase.getAdvanceAmount();
        balance.setAdvanceAmount(purchase.getAdvanceAmount());
        balance.setCurrentBalance(newBalance);
        balance.setTotalAmount(purchase.getTotalAmount());

        if (newBalance>0)
        {
            balance.setStatus(SupplierBalance.Status.PENDING);
        }
        balance.setStatus(SupplierBalance.Status.PAID);
        supplierBalanceRepository.save(balance);

        //Update SupplierProduct

        for (PurchaseDetails detail : purchase.getItems()) {

            Integer supplierId = purchase.getSupplier().getSupplierId();
            Integer productId  = detail.getProduct().getProductId();
            Double purchasePrice = detail.getRate();

            // 🔥 Auto UPDATE supplierproduct
            supplierProductService.updateOrCreate(supplierId, productId, purchasePrice);
        }

        return "Purchase created. Updated supplier balance: " + newBalance;
    }


    public List<PurchaseDTO> viewPurchase() {

        List<Purchase> purchases = purchaseRepository.findAll();
        List<PurchaseDTO> purchaseDTOList = new ArrayList<>();

        for (Purchase purchase : purchases) {

            PurchaseDTO dto = new PurchaseDTO();
            dto.setPurchaseId(purchase.getPurchaseId());
            dto.setPurchaseDate(purchase.getPurchaseDate());
            dto.setTotalAmount(purchase.getTotalAmount());

            if (purchase.getSupplier() != null) {
                SupplierDTO supplierDTO = new SupplierDTO();
                supplierDTO.setSupplierId(purchase.getSupplier().getSupplierId());
                supplierDTO.setName(purchase.getSupplier().getSupplierName());
                supplierDTO.setAddress(purchase.getSupplier().getAddress());
                supplierDTO.setPhone(purchase.getSupplier().getContactNo());
                dto.setSupplier(supplierDTO);
            }

            List<PurchaseDetailsDTO> detailsDTOList = new ArrayList<>();
            for (PurchaseDetails purchaseDetails: purchase.getItems()) {

                    PurchaseDetailsDTO purchaseDetailsDTO = new PurchaseDetailsDTO();
                    purchaseDetailsDTO.setPurchaseDetailsId(purchaseDetails.getPurchaseDetailsId());
                    purchaseDetailsDTO.setQuantity(purchaseDetails.getQuantity());
                    purchaseDetailsDTO.setRate(purchaseDetails.getRate());
                    purchaseDetailsDTO.setTotalAmount(purchaseDetails.getTotalAmount());
                    purchaseDetailsDTO.setPurchaseId(purchaseDetails.getPurchase().getPurchaseId());
                    purchaseDetailsDTO.setProductId(purchaseDetails.getProduct().getProductId());

                detailsDTOList.add(purchaseDetailsDTO);
            }
            dto.setItems(detailsDTOList);
            // Add to list
            purchaseDTOList.add(dto);
        }
        return purchaseDTOList;
    }
}

