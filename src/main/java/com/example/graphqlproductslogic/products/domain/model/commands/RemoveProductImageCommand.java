package com.example.graphqlproductslogic.products.domain.model.commands;

public record RemoveProductImageCommand(
    Long productId,
    Long imageId
) {
}
