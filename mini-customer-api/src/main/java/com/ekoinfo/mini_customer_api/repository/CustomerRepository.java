package com.ekoinfo.mini_customer_api.repository;


import com.ekoinfo.mini_customer_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
