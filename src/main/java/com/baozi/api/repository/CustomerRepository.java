package com.baozi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.api.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
