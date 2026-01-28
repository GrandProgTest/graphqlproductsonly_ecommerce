package com.example.graphqlproductslogic.products.domain.model.commands;

public record LikeProductCommand(
    Long userId,
    Long productId
) {
}
