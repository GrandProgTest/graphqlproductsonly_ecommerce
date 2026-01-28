package com.example.graphqlproductslogic.products.domain.model.commands;

public record UpdateCategoryCommand(
    Long categoryId,
    String name
) {
}
