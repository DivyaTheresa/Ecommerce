package com.ecommerce.controller;

import com.ecommerce.dto.Invoice.InvoiceCreateRequest;
import com.ecommerce.dto.Invoice.InvoiceResponse;
import com.ecommerce.dto.Invoice.InvoiceUpdateRequest;
import com.ecommerce.service.InvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    public ResponseEntity<InvoiceResponse> createInvoice(@Valid @RequestBody InvoiceCreateRequest request) {
        InvoiceResponse response = invoiceService.createInvoice(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponse> getInvoice(@PathVariable Long id) {
        InvoiceResponse response = invoiceService.getInvoice(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<InvoiceResponse> getInvoiceByOrder(@PathVariable Long orderId) {
        InvoiceResponse response = invoiceService.getInvoiceByOrder(orderId);
        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<InvoiceResponse> updateInvoice(@Valid @RequestBody InvoiceUpdateRequest request) {
        InvoiceResponse updated = invoiceService.updateInvoice(request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoice(@PathVariable Long id) {
        invoiceService.deleteInvoice(id);
        return ResponseEntity.noContent().build();
    }
}