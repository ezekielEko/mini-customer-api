package com.ekoinfo.mini_customer_api.service;

import com.ekoinfo.mini_customer_api.entity.Customer;
import com.ekoinfo.mini_customer_api.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public Customer save(Customer customer) {
        return repository.save(customer);
    }

    // ✅ Get customer by id
    public Optional<Customer> findById(Long id) {
        return repository.findById(id);
    }
}

