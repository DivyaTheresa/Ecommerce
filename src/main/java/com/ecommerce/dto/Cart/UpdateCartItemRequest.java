package com.ecommerce.dto.Cart;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UpdateCartItemRequest {

    @NotNull
    private Long cartItemId;

    @NotNull
    @Positive
    private Integer quantity;
}
