package com.ecommerce.dto.Order;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderUpdateStatusRequest {
    @NotBlank
    private String status;
}