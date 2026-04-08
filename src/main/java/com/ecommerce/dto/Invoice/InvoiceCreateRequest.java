package com.ecommerce.dto.Invoice;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InvoiceCreateRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private String invoiceNumber;
}