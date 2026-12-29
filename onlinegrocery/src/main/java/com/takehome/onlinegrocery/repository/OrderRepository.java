package com.takehome.onlinegrocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.takehome.onlinegrocery.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
