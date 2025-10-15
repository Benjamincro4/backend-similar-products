package com.example.similarproducts.repository;

import com.example.similarproducts.model.ProductDetail;
import reactor.core.publisher.Mono;
import java.util.List;

public interface ProductRepository {
    Mono<List<String>> getSimilarIds(String productId);
    Mono<ProductDetail> getProductById(String productId);
}
