package com.dukaansaathi.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.dukaansaathi.model.*;
import com.dukaansaathi.repository.*;

@Service
public class BillService {
    private final BillRepository bills;
    private final ProductRepository products;
    public BillService(BillRepository bills, ProductRepository products){this.bills=bills;this.products=products;}

    public List<Bill> all(){return bills.findAll();}
    public List<Bill> unpaid(){return bills.findByPaymentStatusIgnoreCase("UNPAID");}
    public Bill create(Bill request){
        if(request.getItems()==null || request.getItems().isEmpty()) throw new IllegalArgumentException("Add at least one item");
        List<BillItem> prepared=new ArrayList<>();
        double total=0;
        for(BillItem input:request.getItems()){
            Product p=products.findById(input.getProductId()).orElseThrow(() -> new IllegalArgumentException("Product not found: "+input.getProductId()));
            if(input.getQuantity()<=0) throw new IllegalArgumentException("Quantity must be greater than zero");
            if(p.getQuantity()<input.getQuantity()) throw new IllegalArgumentException("Insufficient stock for "+p.getName());
            BillItem item=new BillItem();
            item.setProductId(p.getId()); item.setProductName(p.getName());
            item.setQuantity(input.getQuantity()); item.setPrice(p.getPrice());
            item.setLineTotal(Math.round(p.getPrice()*input.getQuantity()*100.0)/100.0);
            total+=item.getLineTotal(); prepared.add(item);
            p.setQuantity(p.getQuantity()-input.getQuantity()); products.save(p);
        }
        request.setItems(prepared); request.setTotal(Math.round(total*100.0)/100.0);
        request.setPaymentStatus("PAID".equalsIgnoreCase(request.getPaymentStatus())?"PAID":"UNPAID");
        request.setCreatedAt(LocalDateTime.now());
        return bills.save(request);
    }
    public Bill updateStatus(String id,String status){
        Bill b=bills.findById(id).orElseThrow(() -> new IllegalArgumentException("Bill not found"));
        if(!"PAID".equalsIgnoreCase(status) && !"UNPAID".equalsIgnoreCase(status)) throw new IllegalArgumentException("Status must be PAID or UNPAID");
        b.setPaymentStatus(status.toUpperCase()); return bills.save(b);
    }
}
