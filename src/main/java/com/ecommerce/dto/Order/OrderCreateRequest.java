package com.ecommerce.dto.Order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderCreateRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long productId;

    @NotBlank
    private String status;
}