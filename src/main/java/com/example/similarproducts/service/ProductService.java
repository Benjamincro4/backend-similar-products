package com.example.similarproducts.service;

import com.example.similarproducts.model.ProductDetail;
import reactor.core.publisher.Mono;
import java.util.List;

public interface ProductService {
    Mono<List<ProductDetail>> getSimilarProducts(String productId);
}
