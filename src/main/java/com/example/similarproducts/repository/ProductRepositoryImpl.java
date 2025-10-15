package com.example.similarproducts.repository;

import com.example.similarproducts.model.ProductDetail;
import com.example.similarproducts.utils.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final WebClient webClient;

    public ProductRepositoryImpl(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<List<String>> getSimilarIds(String productId) {
        return webClient.get()
                .uri("/product/{id}/similarids", productId)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(), resp -> {
                    if (resp.statusCode() == HttpStatus.NOT_FOUND) {
                        return Mono.error(new NotFoundException("Product %s not found".formatted(productId)));
                    }
                    return Mono.error(new RuntimeException("Error fetching similar IDs"));
                })
                .bodyToFlux(String.class)
                .collectList();
    }

    @Override
    public Mono<ProductDetail> getProductById(String productId) {
        return webClient.get()
                .uri("/product/{id}", productId)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(), resp -> {
                    if (resp.statusCode() == HttpStatus.NOT_FOUND) {
                        return Mono.error(new NotFoundException("Product %s not found".formatted(productId)));
                    }
                    return Mono.error(new RuntimeException("Error fetching product detail"));
                })
                .bodyToMono(ProductDetail.class);
    }
}
