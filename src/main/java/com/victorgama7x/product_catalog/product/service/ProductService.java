package com.victorgama7x.product_catalog.product.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.victorgama7x.product_catalog.product.dto.PageResponse;
import com.victorgama7x.product_catalog.product.dto.ProductDTO;
import com.victorgama7x.product_catalog.product.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public PageResponse<ProductDTO> list(int pageNumber) {
        Pageable pageable = PageRequest.of(pageNumber, 100);
        Page<ProductDTO> page = productRepository.findAll(pageable).map(ProductDTO::from);

        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages());
    }
}
