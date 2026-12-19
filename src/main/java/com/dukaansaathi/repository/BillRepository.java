package com.dukaansaathi.repository;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.dukaansaathi.model.Bill;
public interface BillRepository extends MongoRepository<Bill, String> {
    List<Bill> findByPaymentStatusIgnoreCase(String paymentStatus);
}
