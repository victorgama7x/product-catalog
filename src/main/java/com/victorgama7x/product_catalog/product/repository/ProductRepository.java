package com.victorgama7x.product_catalog.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.victorgama7x.product_catalog.product.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
