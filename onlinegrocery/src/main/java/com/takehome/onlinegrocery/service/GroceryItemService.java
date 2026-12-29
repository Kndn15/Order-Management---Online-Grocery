package com.takehome.onlinegrocery.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.takehome.onlinegrocery.exceptions.ResourceNotFoundException;
import com.takehome.onlinegrocery.model.GroceryItem;
import com.takehome.onlinegrocery.repository.GroceryItemRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
public class GroceryItemService {

    private final GroceryItemRepository groceryItemRepository;

    public GroceryItemService(GroceryItemRepository groceryItemRepository) {
        this.groceryItemRepository = groceryItemRepository;
    }

    public GroceryItem createItem(GroceryItem item) {
        GroceryItem saved = groceryItemRepository.save(item);
        log.info("Created grocery item id={}", saved.getGrocery_item_id());
        return saved;
    }

    @Transactional(readOnly = true)
    public List<GroceryItem> getAllItems() {
        return groceryItemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public GroceryItem getItemById(Long id) {
        return groceryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));
    }

    public GroceryItem updateItem(Long id, GroceryItem updated) {
        GroceryItem existing = getItemById(id);
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setQuantity(updated.getQuantity());
        GroceryItem saved = groceryItemRepository.save(existing);
        log.info("Updated grocery item id={}", saved.getGrocery_item_id());
        return saved;
    }

    public void deleteItem(Long id) {
        GroceryItem existing = getItemById(id);
        groceryItemRepository.delete(existing);
        log.info("Deleted grocery item id={}", id);
    }
}