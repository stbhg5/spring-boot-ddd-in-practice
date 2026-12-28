package com.grepp.monolithic.product.service;

import com.grepp.monolithic.product.domain.Product;
import com.grepp.monolithic.product.dto.ProductCreateRequest;
import com.grepp.monolithic.product.dto.ProductUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    /**
     * 상품 생성
     * @param request
     * @return Product
     */
    Product create(ProductCreateRequest request);

    /**
     * 상품ID로 조회
     * @param productId
     * @return Product
     */
    Product getById(UUID productId);

    /**
     * 전체 상품조회
     * @return List
     */
    List<Product> getAll();

    /**
     * 상품 수정
     * @param productId
     * @param request
     * @return Product
     */
    Product update(UUID productId, ProductUpdateRequest request);

    /**
     * 상품 삭제
     * @param productId
     */
    void delete(UUID productId);

}