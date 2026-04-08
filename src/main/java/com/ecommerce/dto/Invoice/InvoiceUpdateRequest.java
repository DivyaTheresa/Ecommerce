package com.ecommerce.dto.Invoice;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InvoiceUpdateRequest {

    @NotNull
    private Long id;

    @NotNull
    private String invoiceNumber;
}