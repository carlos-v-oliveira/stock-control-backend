package com.stock.control.repositories;

import com.stock.control.domain.product.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    boolean existsByCode(String code);
    Product findByCode(String code);
    Page<Product> findAll(Pageable pageable);
}
