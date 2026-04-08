package com.ecommerce.dto.Order_Item;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderItemCreateRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private Long productId;

    @NotNull
    @Positive
    private Integer quantity;
}