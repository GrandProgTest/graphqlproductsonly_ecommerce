package com.example.graphqlproductslogic.products.domain.services;

import com.example.graphqlproductslogic.products.domain.model.aggregates.Product;
import com.example.graphqlproductslogic.products.domain.model.queries.GetActiveProductsQuery;
import com.example.graphqlproductslogic.products.domain.model.queries.GetAllProductsQuery;
import com.example.graphqlproductslogic.products.domain.model.queries.GetProductByIdQuery;

import java.util.List;
import java.util.Optional;

public interface ProductQueryService {
    Optional<Product> handle(GetProductByIdQuery query);
    List<Product> handle(GetAllProductsQuery query);
    List<Product> handle(GetActiveProductsQuery query);
}
