package com.ecommerce.dto.Invoice;

import lombok.Data;

@Data
public class InvoiceResponse {

    private Long id;
    private Long orderId;
    private String invoiceNumber;
}