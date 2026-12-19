
package com.dukaansaathi.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.dukaansaathi.model.Product;
import com.dukaansaathi.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="*")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable String id) {
        return service.get(id);
    }

    @PostMapping
    public Product create(@RequestBody Product p) {
        p.setId(null);
        return service.save(p);
    }

    // NEW: Bulk product upload
    @PostMapping("/bulk")
    public List<Product> bulkUpload(@RequestBody List<Product> products) {

        for (Product p : products) {
            p.setId(null);
            service.save(p);
        }

        return products;
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id, @RequestBody Product p) {
        p.setId(id);
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        service.all().forEach(p -> service.delete(p.getId()));
    }
}
