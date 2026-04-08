package com.ecommerce.dto.Cart;

import lombok.Data;

@Data
public class CartResponse {

    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
}