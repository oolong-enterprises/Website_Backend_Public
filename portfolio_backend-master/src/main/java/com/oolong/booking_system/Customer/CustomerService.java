package com.oolong.booking_system.Customer;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


/*
        * CRUD logic for customer input form
        * handles basic search queries
 */
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return (List<Customer>) customerRepository.findAll();
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Customer not found with id: " + id));
    }

    public CustomerDto addCustomer(Customer customer) {
        customerRepository.save(customer);
        return customer.toDto();
    }

    public Customer updateCustomer(Customer updatedCustomer) {
        Customer existing = customerRepository.findById(updatedCustomer.getId())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + updatedCustomer.getId()));

        existing.setName(updatedCustomer.getName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setPhoneNumber(updatedCustomer.getPhoneNumber());

        return customerRepository.save(existing);
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
