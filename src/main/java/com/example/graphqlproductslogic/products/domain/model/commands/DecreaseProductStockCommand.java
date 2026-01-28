package com.example.graphqlproductslogic.products.domain.model.commands;

public record DecreaseProductStockCommand(Long productId, int quantity) {
}
