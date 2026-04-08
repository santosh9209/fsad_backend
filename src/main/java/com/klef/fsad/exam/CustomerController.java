package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    // 1. GET all customers
    @GetMapping
    public List<CustomerAccount> getAllCustomers() {
        return customerRepository.findAll();
    }

    // 2. GET customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerAccount> getCustomerById(@PathVariable Long id) {
        Optional<CustomerAccount> customer = customerRepository.findById(id);
        return customer.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // 3. POST new customer
    @PostMapping
    public ResponseEntity<CustomerAccount> createCustomer(@RequestBody CustomerAccount customer) {
        CustomerAccount saved = customerRepository.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 4. PUT update existing customer
    @PutMapping("/{id}")
    public ResponseEntity<CustomerAccount> updateCustomer(@PathVariable Long id, @RequestBody CustomerAccount details) {
        Optional<CustomerAccount> optionalCustomer = customerRepository.findById(id);
        if (optionalCustomer.isPresent()) {
            CustomerAccount existing = optionalCustomer.get();
            if (details.getName() != null) existing.setName(details.getName());
            if (details.getDescription() != null) existing.setDescription(details.getDescription());
            if (details.getDate() != null) existing.setDate(details.getDate());
            if (details.getStatus() != null) existing.setStatus(details.getStatus());
            
            CustomerAccount updated = customerRepository.save(existing);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // 5. DELETE customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
