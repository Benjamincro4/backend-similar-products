package com.example.similarproducts.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductDetail(
        @NotBlank String id,
        @NotBlank String name,
        @NotNull Double price,
        @NotNull Boolean availability
) {}
