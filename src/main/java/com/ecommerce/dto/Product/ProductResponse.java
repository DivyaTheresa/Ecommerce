package com.ecommerce.dto.Product;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long id;
    private Long merchantId;
    private String name;
    private BigDecimal price;
    private Integer stock;
}