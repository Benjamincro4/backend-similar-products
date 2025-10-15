package com.example.similarproducts.service.impl;

import com.example.similarproducts.model.ProductDetail;
import com.example.similarproducts.repository.ProductRepository;
import com.example.similarproducts.service.ProductService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<List<ProductDetail>> getSimilarProducts(String productId) {
        return repository.getSimilarIds(productId)
                .flatMap(ids ->
                        Flux.fromIterable(ids)
                                .concatMap(repository::getProductById)
                                .collectList()
                );
    }
}
