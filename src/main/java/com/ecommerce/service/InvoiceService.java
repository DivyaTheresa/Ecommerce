package com.ecommerce.service;

import com.ecommerce.dto.Invoice.InvoiceCreateRequest;
import com.ecommerce.dto.Invoice.InvoiceResponse;
import com.ecommerce.dto.Invoice.InvoiceUpdateRequest;
import com.ecommerce.entities.Invoice;
import com.ecommerce.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceResponse createInvoice(InvoiceCreateRequest req) {
        Invoice invoice = new Invoice();
        invoice.setOrderId(req.getOrderId());
        invoice.setInvoiceNumber(req.getInvoiceNumber());

        Invoice saved = invoiceRepository.save(invoice);
        return toResponse(saved);
    }

    public InvoiceResponse getInvoice(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found: " + id));

        return toResponse(invoice);
    }

    public InvoiceResponse getInvoiceByOrder(Long orderId) {
        Invoice invoice = invoiceRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Invoice not found for order: " + orderId));

        return toResponse(invoice);
    }

    public InvoiceResponse updateInvoice(InvoiceUpdateRequest req) {
        Invoice invoice = invoiceRepository.findById(req.getId())
                .orElseThrow(() -> new RuntimeException("Invoice not found: " + req.getId()));

        invoice.setInvoiceNumber(req.getInvoiceNumber());

        Invoice saved = invoiceRepository.save(invoice);
        return toResponse(saved);
    }

    public void deleteInvoice(Long id) {
        if (!invoiceRepository.existsById(id)) {
            throw new RuntimeException("Invoice not found: " + id);
        }
        invoiceRepository.deleteById(id);
    }

    private InvoiceResponse toResponse(Invoice invoice) {
        InvoiceResponse res = new InvoiceResponse();
        res.setId(invoice.getId());
        res.setOrderId(invoice.getOrderId());
        res.setInvoiceNumber(invoice.getInvoiceNumber());
        return res;
    }
}