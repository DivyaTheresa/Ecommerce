package com.ecommerce.dto.Order;

import lombok.Data;

@Data
public class OrderResponse {

    private Long id;
    private Long userId;
    private Long productId;
    private String status;
}