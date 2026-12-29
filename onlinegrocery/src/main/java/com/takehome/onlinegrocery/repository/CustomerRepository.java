package com.takehome.onlinegrocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.takehome.onlinegrocery.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
