package com.example.graphqlproductslogic.products.domain.model.commands;

public record UnlikeProductCommand(
    Long userId,
    Long productId
) {
}
