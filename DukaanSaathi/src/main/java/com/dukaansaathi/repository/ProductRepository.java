package com.dukaansaathi.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.dukaansaathi.model.Product;
public interface ProductRepository extends MongoRepository<Product, String> {}
