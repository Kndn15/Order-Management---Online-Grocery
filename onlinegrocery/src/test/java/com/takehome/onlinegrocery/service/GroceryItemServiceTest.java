package com.takehome.onlinegrocery.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.takehome.onlinegrocery.exceptions.ResourceNotFoundException;
import com.takehome.onlinegrocery.model.GroceryItem;
import com.takehome.onlinegrocery.repository.GroceryItemRepository;

@ExtendWith(MockitoExtension.class)
class GroceryItemServiceTest {

    @Mock
    private GroceryItemRepository groceryItemRepository;

    @InjectMocks
    private GroceryItemService groceryItemService;

    @Test
    void createItem_savesAndReturnsItem() {
        GroceryItem input = new GroceryItem(null, "Milk", "Dairy", 60.0, 10);
        GroceryItem saved = new GroceryItem(1L, "Milk", "Dairy", 60.0, 10);
        when(groceryItemRepository.save(input)).thenReturn(saved);

        GroceryItem result = groceryItemService.createItem(input);

        assertEquals(1L, result.getGrocery_item_id());
        verify(groceryItemRepository).save(input);
    }

    @Test
    void getItemById_whenMissing_throwsNotFound() {
        when(groceryItemRepository.findById(404L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> groceryItemService.getItemById(404L));
    }

    @Test
    void getAllItems_returnsList() {
        when(groceryItemRepository.findAll()).thenReturn(List.of(new GroceryItem(1L, "Rice", "Grains", 120.0, 5)));

        assertEquals(1, groceryItemService.getAllItems().size());
    }

    @Test
    void updateItem_updatesFields() {
        GroceryItem existing = new GroceryItem(1L, "Milk", "Dairy", 60.0, 10);
        GroceryItem updated = new GroceryItem(null, "Almond Milk", "Dairy", 90.0, 20);
        when(groceryItemRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(groceryItemRepository.save(any(GroceryItem.class))).thenAnswer(inv -> inv.getArgument(0));

        GroceryItem result = groceryItemService.updateItem(1L, updated);

        assertEquals("Almond Milk", result.getName());
        assertEquals(90.0, result.getPrice());
    }

    @Test
    void deleteItem_whenExists_deletes() {
        GroceryItem existing = new GroceryItem(1L, "Milk", "Dairy", 60.0, 10);
        when(groceryItemRepository.findById(1L)).thenReturn(Optional.of(existing));

        groceryItemService.deleteItem(1L);

        verify(groceryItemRepository).delete(existing);
    }
}