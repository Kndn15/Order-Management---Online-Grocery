package com.takehome.onlinegrocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.takehome.onlinegrocery.model.GroceryItem;

public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {

}
