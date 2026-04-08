package com.ecommerce.dto.Order_Item;

import lombok.Data;

@Data
public class OrderItemResponse {

    private Long id;
    private Long orderId;
    private Long productId;
    private Integer quantity;
}