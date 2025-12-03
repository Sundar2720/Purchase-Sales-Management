package com.example.Purchase.Controller;

import com.example.Purchase.Entity.Sales.Customer;
import com.example.Purchase.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/create")
    public Customer addCustomer(@RequestBody Customer customer)
    {
        return customerService.addCustomer(customer);
    }

    @GetMapping("/show")
    public List<Customer> viewCustomer()
    {
        return customerService.viewCustomer();
    }
}
