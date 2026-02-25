package com.victorgama7x.product_catalog.product.dto;

import java.math.BigDecimal;

import com.victorgama7x.product_catalog.product.model.Product;

public record ProductDTO(String name, BigDecimal price) {
    public static ProductDTO from(Product product) {
        return new ProductDTO(
                product.getName(),
                product.getPrice());
    }
}
