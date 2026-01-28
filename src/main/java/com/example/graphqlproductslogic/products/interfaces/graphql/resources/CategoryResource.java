package com.example.graphqlproductslogic.products.interfaces.graphql.resources;

import java.time.LocalDateTime;

public record CategoryResource(
    Long id,
    String name,
    LocalDateTime createdAt
) {}
