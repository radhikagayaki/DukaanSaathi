package com.dukaansaathi.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.dukaansaathi.model.Product;
import com.dukaansaathi.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo){this.repo=repo;}
    public List<Product> all(){return repo.findAll();}
    public Product get(String id){return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found: "+id));}
    public Product save(Product p){
        if(p.getName()==null || p.getName().isBlank()) throw new IllegalArgumentException("Product name is required");
        if(p.getPrice()<0 || p.getQuantity()<0) throw new IllegalArgumentException("Price and quantity cannot be negative");
        return repo.save(p);
    }
    public void delete(String id){repo.deleteById(id);}
    public long count(){return repo.count();}
}
