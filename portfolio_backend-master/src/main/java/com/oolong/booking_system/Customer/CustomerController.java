package com.oolong.booking_system.Customer;

import com.oolong.booking_system.config.Dto;
import com.oolong.booking_system.config.ErrorDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/*
        * CRUD logic for customer input form
        * endpoints for frontend access to customer table
 */
@RestController
@RequestMapping("/customer")
@CrossOrigin(origins = "https://portfolio-seemar.netlify.app", allowCredentials = "true")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/getCustomerList")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{customerId}")
    public Customer getCustomer(@PathVariable Long customerId) {
        return customerService.getCustomer(customerId);
    }

    @PostMapping("/Post")
    public Dto addCustomer(@RequestBody Customer customer) {
        // Name: only letters, spaces, hyphen, apostrophe (e.g., O'Neil, Anne-Marie)
        if (!customer.getName()
                .matches("^[A-Za-z]+([ '-][A-Za-z]+)*$")) {
            return new ErrorDto("Invalid name");
        }

        // Phone: must be 10 digits, optional country code (+1), allow dashes, spaces, or parentheses
        if (!customer.getPhoneNumber()
                .matches("^(\\+\\d{1,3}[- ]?)?\\(?\\d{3}\\)?[- ]?\\d{3}[- ]?\\d{4}$")) {
            return new ErrorDto("Invalid phone number");
        }

        // Email: stricter pattern (username@domain.tld, requires at least 2-letter TLD)
        if (!customer.getEmail()
                .matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return new ErrorDto("Invalid email");
        }

        // Description: letters, digits, punctuation, at least 1 character, max ~200 (adjust length)
        if (!customer.getDescription()
                .matches("^[A-Za-z0-9 ,.!?;:'\"()\\-]{1,200}$")) {
            return new ErrorDto("Invalid description");
        }

        return customerService.addCustomer(customer);
    }


    @PutMapping("/{customerId}")
    public Customer updateCustomer(@RequestBody Customer customer, @PathVariable Long customerId) {
        customer.setId(customerId);
        return customerService.updateCustomer(customer);

    }

    @DeleteMapping("/{customerId}")
    public void deleteCustomer(@PathVariable Long customerId) {
        customerService.deleteCustomer(customerId);
    }

}
