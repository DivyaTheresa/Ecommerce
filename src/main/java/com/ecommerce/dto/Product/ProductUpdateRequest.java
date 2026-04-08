package com.ecommerce.dto.Product;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {

    private String name;

    @Positive
    private BigDecimal price;

    @PositiveOrZero
    private Integer stock;
}