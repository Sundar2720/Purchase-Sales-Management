package com.example.Purchase.Service;

import com.example.Purchase.Entity.Sales.Customer;
import com.example.Purchase.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> viewCustomer() {
        return customerRepository.findAll();
    }
}
