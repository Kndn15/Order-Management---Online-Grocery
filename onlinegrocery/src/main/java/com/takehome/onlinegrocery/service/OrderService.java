package com.takehome.onlinegrocery.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.takehome.onlinegrocery.exceptions.ResourceNotFoundException;
import com.takehome.onlinegrocery.model.Customer;
import com.takehome.onlinegrocery.model.GroceryItem;
import com.takehome.onlinegrocery.model.Order;
import com.takehome.onlinegrocery.repository.CustomerRepository;
import com.takehome.onlinegrocery.repository.GroceryItemRepository;
import com.takehome.onlinegrocery.repository.OrderRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final GroceryItemRepository groceryItemRepository;

    public OrderService(
            OrderRepository orderRepository,
            CustomerRepository customerRepository,
            GroceryItemRepository groceryItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.groceryItemRepository = groceryItemRepository;
    }

    public Order createOrder(Long customerId, List<Long> itemIds, LocalDate orderDate) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

        List<GroceryItem> items = resolveItems(itemIds);
        double totalPrice = calculateTotal(items);

        Order order = new Order();
        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setOrderDate(orderDate != null ? orderDate : LocalDate.now());
        order.setTotalPrice(totalPrice);

        Order saved = orderRepository.save(order);
        log.info("Created order id={} for customer id={} total={}",
                saved.getOrder_id(), customerId, saved.getTotalPrice());
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public Order updateOrder(Long id, Long customerId, List<Long> itemIds, LocalDate orderDate) {
        Order existing = getOrderById(id);

        if (customerId != null) {
            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));
            existing.setCustomer(customer);
        }
        if (itemIds != null && !itemIds.isEmpty()) {
            List<GroceryItem> items = resolveItems(itemIds);
            existing.setGroceryItems(items);
            existing.setTotalPrice(calculateTotal(items));
        }
        if (orderDate != null) {
            existing.setOrderDate(orderDate);
        }

        Order saved = orderRepository.save(existing);
        log.info("Updated order id={}", saved.getOrder_id());
        return saved;
    }

    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        orderRepository.delete(existing);
        log.info("Deleted order id={}", id);
    }

    private List<GroceryItem> resolveItems(List<Long> itemIds) {
        if (itemIds == null || itemIds.isEmpty()) {
            throw new ResourceNotFoundException("At least one grocery item ID is required");
        }
        return itemIds.stream()
                .map(itemId -> groceryItemRepository.findById(itemId)
                        .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + itemId)))
                .toList();
    }

    private double calculateTotal(List<GroceryItem> items) {
        return items.stream()
                .mapToDouble(item -> item.getPrice() != null ? item.getPrice() : 0.0)
                .sum();
    }
}