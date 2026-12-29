package com.takehome.onlinegrocery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.takehome.onlinegrocery.model.GroceryItem;
import com.takehome.onlinegrocery.service.GroceryItemService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/items")
public class GroceryItemController {

    private final GroceryItemService groceryItemService;

    public GroceryItemController(GroceryItemService groceryItemService) {
        this.groceryItemService = groceryItemService;
    }

    @PostMapping
    public ResponseEntity<GroceryItem> create(@RequestBody GroceryItem item) {
        log.info("POST /api/items");
        return ResponseEntity.status(HttpStatus.CREATED).body(groceryItemService.createItem(item));
    }

    @GetMapping
    public List<GroceryItem> getAll() {
        return groceryItemService.getAllItems();
    }

    @GetMapping("/{id}")
    public GroceryItem getById(@PathVariable Long id) {
        return groceryItemService.getItemById(id);
    }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem item) {
        log.info("PUT /api/items/{}", id);
        return groceryItemService.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("DELETE /api/items/{}", id);
        groceryItemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}