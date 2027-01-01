package com.grepp.clean.product.adapter.out.persistence;

import com.grepp.clean.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<Product, UUID> {
}