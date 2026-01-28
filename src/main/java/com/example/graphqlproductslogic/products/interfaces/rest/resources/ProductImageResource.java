package com.example.graphqlproductslogic.products.interfaces.rest.resources;

import java.time.LocalDateTime;

public record ProductImageResource(
    Long id,
    Long productId,
    String imageUrl,
    Boolean isPrimary,
    LocalDateTime createdAt
) {}
