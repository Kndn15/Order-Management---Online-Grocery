package com.takehome.onlinegrocery.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.takehome.onlinegrocery.exceptions.ResourceNotFoundException;
import com.takehome.onlinegrocery.model.Customer;
import com.takehome.onlinegrocery.model.GroceryItem;
import com.takehome.onlinegrocery.model.Order;
import com.takehome.onlinegrocery.repository.CustomerRepository;
import com.takehome.onlinegrocery.repository.GroceryItemRepository;
import com.takehome.onlinegrocery.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private GroceryItemRepository groceryItemRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createOrder_computesTotalAndSaves() {
        Customer customer = new Customer(1L, "Priya Sharma", "priya.sharma@example.com", "Bengaluru", "9876543210");
        GroceryItem milk = new GroceryItem(10L, "Milk", "Dairy", 60.0, 5);
        GroceryItem bread = new GroceryItem(11L, "Bread", "Bakery", 40.0, 3);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(groceryItemRepository.findById(10L)).thenReturn(Optional.of(milk));
        when(groceryItemRepository.findById(11L)).thenReturn(Optional.of(bread));
        when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
            Order o = inv.getArgument(0);
            o.setOrder_id(100L);
            return o;
        });

        Order created = orderService.createOrder(1L, List.of(10L, 11L), LocalDate.of(2026, 12, 29));

        assertEquals(100L, created.getOrder_id());
        assertEquals(100.0, created.getTotalPrice());
        assertEquals(2, created.getGroceryItems().size());
        assertNotNull(created.getCustomer());
    }

    @Test
    void createOrder_missingCustomer_throwsNotFound() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> orderService.createOrder(99L, List.of(10L), null)
        );
    }

    @Test
    void getOrderById_whenMissing_throwsNotFound() {
        when(orderRepository.findById(55L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> orderService.getOrderById(55L));
    }

    @Test
    void deleteOrder_whenExists_deletes() {
        Order existing = new Order();
        existing.setOrder_id(1L);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(existing));

        orderService.deleteOrder(1L);

        verify(orderRepository).delete(existing);
    }
}