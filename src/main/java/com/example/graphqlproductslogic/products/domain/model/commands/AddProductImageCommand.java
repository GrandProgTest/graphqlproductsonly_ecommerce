package com.example.graphqlproductslogic.products.domain.model.commands;

public record AddProductImageCommand(
    Long productId,
    String imageUrl,
    Boolean isPrimary
) {
}
