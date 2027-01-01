package com.grepp.clean.product.application.port.in;

import com.grepp.clean.product.domain.Product;
import com.grepp.clean.product.dto.request.ProductCreateRequest;
import com.grepp.clean.product.dto.request.ProductUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface ProductUseCase {

    Product create(ProductCreateRequest request);

    Product getById(UUID productId);

    List<Product> getAll();

    Product update(UUID productId, ProductUpdateRequest request);

    void delete(UUID productId);

}