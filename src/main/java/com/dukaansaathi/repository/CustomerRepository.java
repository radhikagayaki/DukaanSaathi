package com.dukaansaathi.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.dukaansaathi.model.Customer;
public interface CustomerRepository extends MongoRepository<Customer, String> {}
