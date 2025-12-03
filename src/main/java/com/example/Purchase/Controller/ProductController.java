package com.example.Purchase.Controller;

import com.example.Purchase.Entity.Purchase.Product;
import com.example.Purchase.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/create")
    public Product addProduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }

    @GetMapping("/show")
    public List<Product> viewProduct()
    {
        return productService.viewProduct();
    }

    @GetMapping("/show/{productId}")
    public Product viewOneProduct(@PathVariable Integer productId)
    {

        return productService.viewOneProduct(productId);
    }

}
