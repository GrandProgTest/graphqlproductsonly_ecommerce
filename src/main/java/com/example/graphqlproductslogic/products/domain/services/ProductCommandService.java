package com.example.graphqlproductslogic.products.domain.services;

import com.example.graphqlproductslogic.products.domain.model.aggregates.Product;
import com.example.graphqlproductslogic.products.domain.model.commands.AssignCategoryToProductCommand;
import com.example.graphqlproductslogic.products.domain.model.commands.CreateProductCommand;
import com.example.graphqlproductslogic.products.domain.model.commands.DeleteProductCommand;
import com.example.graphqlproductslogic.products.domain.model.commands.UpdateProductCommand;

import java.util.Optional;

public interface ProductCommandService {
    Long handle (CreateProductCommand command);
    Optional<Product> handle (UpdateProductCommand command);
    void handle(DeleteProductCommand command);
    Optional<Product> handle(AssignCategoryToProductCommand command);
}
