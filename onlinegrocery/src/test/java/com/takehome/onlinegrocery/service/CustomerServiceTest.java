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
import com.takehome.onlinegrocery.model.Customer;
import com.takehome.onlinegrocery.repository.CustomerRepository;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void createCustomer_savesAndReturnsCustomer() {
        Customer input = new Customer(null, "Priya Sharma", "priya.sharma@example.com", "Bengaluru", "9876543210");
        Customer saved = new Customer(1L, "Priya Sharma", "priya.sharma@example.com", "Bengaluru", "9876543210");
        when(customerRepository.save(input)).thenReturn(saved);

        Customer result = customerService.createCustomer(input);

        assertEquals(1L, result.getCustomer_id());
        verify(customerRepository).save(input);
    }

    @Test
    void getCustomerById_whenMissing_throwsNotFound() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> customerService.getCustomerById(99L));
    }

    @Test
    void getAllCustomers_returnsList() {
        Customer c = new Customer(1L, "Rahul Verma", "rahul.verma@example.com", "Pune", "9876543211");
        when(customerRepository.findAll()).thenReturn(List.of(c));

        List<Customer> result = customerService.getAllCustomers();

        assertEquals(1, result.size());
    }

    @Test
    void updateCustomer_updatesFields() {
        Customer existing = new Customer(1L, "Ananya Rao", "ananya.rao@example.com", "Chennai", "9876543212");
        Customer updated = new Customer(null, "Ananya Nair", "ananya.nair@example.com", "Hyderabad", "9876543213");
        when(customerRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(customerRepository.save(any(Customer.class))).thenAnswer(inv -> inv.getArgument(0));

        Customer result = customerService.updateCustomer(1L, updated);

        assertEquals("Ananya Nair", result.getName());
        assertEquals("ananya.nair@example.com", result.getEmail());
    }

    @Test
    void deleteCustomer_whenExists_deletes() {
        Customer existing = new Customer(1L, "Vikram Nair", "vikram.nair@example.com", "Mumbai", "9876543214");
        when(customerRepository.findById(1L)).thenReturn(Optional.of(existing));

        customerService.deleteCustomer(1L);

        verify(customerRepository).delete(existing);
    }
}