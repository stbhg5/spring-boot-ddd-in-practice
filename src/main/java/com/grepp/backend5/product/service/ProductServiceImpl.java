package com.grepp.backend5.product.service;

import com.grepp.backend5.product.domain.Product;
import com.grepp.backend5.product.dto.ProductCreateRequest;
import com.grepp.backend5.product.dto.ProductUpdateRequest;
import com.grepp.backend5.product.exception.ProductNotFoundException;
import com.grepp.backend5.product.repository.ProductRepository;
import com.grepp.backend5.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    /*
    public com.grepp.backend5.product.service.ProductServiceImpl (ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    */

    @Override
    @Transactional
    public Product create(ProductCreateRequest request) {
        Product product = Product.create(
                toUuid(request.sellerId(), "sellerId"),
                request.name(),
                request.description(),
                request.price(),
                request.stock(),
                request.status(),
                toUuid(request.creatorId(), "creatorId")
        );
        return productRepository.save(product);
    }

    @Override
    public Product getById(UUID productId) {
        return findByIdOrThrow(productId);
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    @Transactional
    public Product update(UUID productId, ProductUpdateRequest request) {
        Product product = findByIdOrThrow(productId);
        product.update(
                request.name(),
                request.description(),
                request.price(),
                request.stock(),
                request.status(),
                toUuid(request.modifierId(), "modifierId")
        );
        return product;
    }

    @Override
    @Transactional
    public void delete(UUID productId) {
        Product product = findByIdOrThrow(productId);
        productRepository.delete(product);
    }

    private UUID toUuid(String rawId, String fieldName) {
        if (rawId == null || rawId.isBlank()) {
            throw new IllegalArgumentException(fieldName + "는 필수 값입니다.");
        }
        try {
            return UUID.fromString(rawId.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(fieldName + "의 UUID 형식이 올바르지 않습니다: " + rawId);
        }
    }

    private Product findByIdOrThrow(UUID productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

}