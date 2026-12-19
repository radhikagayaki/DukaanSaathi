package com.dukaansaathi.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.dukaansaathi.repository.*;
@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins="*")
public class DashboardController {
 private final ProductRepository products; private final BillRepository bills;
 public DashboardController(ProductRepository p,BillRepository b){products=p;bills=b;}
 @GetMapping public Map<String,Object> summary(){
   var all=bills.findAll();
   double sales=all.stream().filter(x->"PAID".equalsIgnoreCase(x.getPaymentStatus())).mapToDouble(x->x.getTotal()).sum();
   double pending=all.stream().filter(x->"UNPAID".equalsIgnoreCase(x.getPaymentStatus())).mapToDouble(x->x.getTotal()).sum();
   return Map.of("productCount",products.count(),"billCount",bills.count(),"paidSales",sales,"pendingAmount",pending);
 }
}
