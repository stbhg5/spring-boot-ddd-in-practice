package com.grepp.hexagonal.product.application.port.in;

import com.grepp.hexagonal.product.domain.Product;
import com.grepp.hexagonal.product.dto.request.ProductCreateRequest;
import com.grepp.hexagonal.product.dto.request.ProductUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface ProductUseCase {

    Product create(ProductCreateRequest request);

    Product getById(UUID productId);

    List<Product> getAll();

    Product update(UUID productId, ProductUpdateRequest request);

    void delete(UUID productId);

}