package com.example.graphqlproductslogic.products.interfaces.graphql.resources;

import java.math.BigDecimal;

public record UpdateProductInput(
    String name,
    String description,
    BigDecimal price,
    Integer stock
) {}
