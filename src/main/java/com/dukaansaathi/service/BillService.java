
package com.dukaansaathi.service;
import java.time.LocalDate;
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

    public BillService(BillRepository bills, ProductRepository products) {
        this.bills = bills;
        this.products = products;
    }

    public List<Bill> all() {
        return bills.findAll();
    }

    public List<Bill> unpaid() {
        return bills.findAll().stream()
                .filter(b -> "UNPAID".equalsIgnoreCase(b.getPaymentStatus())
                        || "PARTIALLY_PAID".equalsIgnoreCase(b.getPaymentStatus()))
                .toList();
    }

    public Bill create(Bill request) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Add at least one item");
        }

        List<BillItem> prepared = new ArrayList<>();
        List<Product> productsToUpdate = new ArrayList<>();

        double total = 0;

        // Prepare bill items and calculate total.
        // Do not deduct stock yet.
        for (BillItem input : request.getItems()) {

            Product p = products.findById(input.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Product not found: " + input.getProductId()));

            if (input.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than zero");
            }

            if (p.getQuantity() < input.getQuantity()) {
                throw new IllegalArgumentException(
                        "Insufficient stock for " + p.getName());
            }

            BillItem item = new BillItem();

            item.setProductId(p.getId());
            item.setProductName(p.getName());
            item.setQuantity(input.getQuantity());
            item.setPrice(p.getPrice());

            item.setLineTotal(round(p.getPrice() * input.getQuantity()));

            total += item.getLineTotal();

            prepared.add(item);
            productsToUpdate.add(p);
        }

        total = round(total);

        // Read payment amounts.
        double cash = round(request.getCashAmount());
        double phonePe = round(request.getPhonePeAmount());
        double credit = round(request.getCreditAmount());

        // Backward compatibility with the old billing page.
        // Old PAID bills are treated as cash payments.
        // Old UNPAID bills are treated as credit.
        if (cash == 0 && phonePe == 0 && credit == 0) {

            if ("PAID".equalsIgnoreCase(request.getPaymentStatus())) {
                cash = total;
            } else {
                credit = total;
            }
        }

        // Validate payment amounts.
        if (cash < 0 || phonePe < 0 || credit < 0) {
            throw new IllegalArgumentException(
                    "Payment amounts cannot be negative");
        }

        double paymentTotal = round(cash + phonePe + credit);

        if (Math.abs(paymentTotal - total) > 0.009) {
            throw new IllegalArgumentException(
                    "Cash + PhonePe + Credit must equal bill total. Bill total: "
                    + total);
        }

        // Set bill details.
        request.setItems(prepared);
        request.setTotal(total);

        request.setCashAmount(cash);
        request.setPhonePeAmount(phonePe);
        request.setCreditAmount(credit);

        // Automatically calculate payment status.
        if (credit == 0) {
            request.setPaymentStatus("PAID");
        } else if (credit == total) {
            request.setPaymentStatus("UNPAID");
        } else {
            request.setPaymentStatus("PARTIALLY_PAID");
        }

        request.setCreatedAt(LocalDateTime.now());

        // Deduct stock only after all validations pass.
        for (int i = 0; i < productsToUpdate.size(); i++) {

            Product p = productsToUpdate.get(i);

            p.setQuantity(
                    p.getQuantity() - prepared.get(i).getQuantity());

            products.save(p);
        }

        return bills.save(request);
    }

    public Bill updateStatus(String id, String status) {

        Bill b = bills.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bill not found"));

        if (!"PAID".equalsIgnoreCase(status)
                && !"UNPAID".equalsIgnoreCase(status)) {

            throw new IllegalArgumentException(
                    "Status must be PAID or UNPAID");
        }

        b.setPaymentStatus(status.toUpperCase());

        return bills.save(b);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
    public List<Bill> dateRange(LocalDate start, LocalDate end) {

        if (start == null || end == null || start.isAfter(end)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        LocalDateTime startDate = start.atStartOfDay();
        LocalDateTime endDate = end.plusDays(1).atStartOfDay();

        return bills.findAll().stream()
                .filter(b -> b.getCreatedAt() != null)
                .filter(b -> !b.getCreatedAt().isBefore(startDate))
                .filter(b -> b.getCreatedAt().isBefore(endDate))
                .toList();
    }

public Bill collectCredit(String id, double amount, String method) {

    Bill bill = bills.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Bill not found"));

    if (amount <= 0) {
        throw new IllegalArgumentException("Amount must be greater than zero");
    }

    if (method == null ||
            (!method.equalsIgnoreCase("CASH")
            && !method.equalsIgnoreCase("PHONEPE"))) {
        throw new IllegalArgumentException("Method must be CASH or PHONEPE");
    }

    if (amount > bill.getCreditAmount()) {
        throw new IllegalArgumentException("Collection cannot exceed outstanding credit");
    }

    amount = Math.round(amount * 100.0) / 100.0;

    if (bill.getPaymentCollections() == null) {
        bill.setPaymentCollections(new ArrayList<>());
    }

    String paymentMethod = method.trim().toUpperCase();

    bill.getPaymentCollections().add(
            new PaymentCollection(amount, paymentMethod, LocalDateTime.now())
    );

    if (paymentMethod.equals("CASH")) {
        bill.setCashAmount(bill.getCashAmount() + amount);
    } else {
        bill.setPhonePeAmount(bill.getPhonePeAmount() + amount);
    }

    bill.setCreditAmount(
            Math.round((bill.getCreditAmount() - amount) * 100.0) / 100.0
    );

    if (bill.getCreditAmount() == 0) {
        bill.setPaymentStatus("PAID");
    } else {
        bill.setPaymentStatus("PARTIALLY_PAID");
    }

    return bills.save(bill);
}
}
