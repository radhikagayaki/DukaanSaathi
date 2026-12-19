
package com.dukaansaathi.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.dukaansaathi.model.Customer;
import com.dukaansaathi.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins="*")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Customer> all() {
        return repo.findAll();
    }

    @PostMapping
    public Customer create(@RequestBody Customer c) {
        c.setId(null);
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repo.deleteById(id);
    }

    @DeleteMapping
    public String deleteAll() {
        repo.deleteAll();
        return "All customers deleted successfully!";
    }
}
