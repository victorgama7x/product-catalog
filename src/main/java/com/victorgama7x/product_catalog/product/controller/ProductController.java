package com.victorgama7x.product_catalog.product.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.victorgama7x.product_catalog.product.dto.PageResponse;
import com.victorgama7x.product_catalog.product.dto.ProductDTO;
import com.victorgama7x.product_catalog.product.service.ProductService;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<ProductDTO>> list(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(productService.list(page));
    }
}
