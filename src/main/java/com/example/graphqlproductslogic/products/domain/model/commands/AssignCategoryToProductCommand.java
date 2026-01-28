package com.example.graphqlproductslogic.products.domain.model.commands;

public record AssignCategoryToProductCommand(
    Long productId,
    Long categoryId
) {
}
