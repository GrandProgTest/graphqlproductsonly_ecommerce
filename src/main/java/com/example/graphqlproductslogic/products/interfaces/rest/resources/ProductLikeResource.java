package com.example.graphqlproductslogic.products.interfaces.rest.resources;

import java.time.LocalDateTime;

public record ProductLikeResource(
    Long userId,
    Long productId,
    LocalDateTime likedAt
) {}
