package com.ecommerce.dto.Order_Item;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderItemUpdateRequest {

    @NotNull
    private Long id;

    @NotNull
    @Positive
    private Integer quantity;
}