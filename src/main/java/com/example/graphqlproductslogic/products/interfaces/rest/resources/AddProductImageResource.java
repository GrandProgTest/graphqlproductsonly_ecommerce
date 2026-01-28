package com.example.graphqlproductslogic.products.interfaces.rest.resources;

public record AddProductImageResource(
    String imageUrl,
    Boolean isPrimary
) {}
