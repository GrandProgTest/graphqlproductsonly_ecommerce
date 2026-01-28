package com.example.graphqlproductslogic.products.domain.services;

import com.example.graphqlproductslogic.products.domain.model.commands.CreateCategoryCommand;
import com.example.graphqlproductslogic.products.domain.model.commands.UpdateCategoryCommand;
import com.example.graphqlproductslogic.products.domain.model.entities.Category;

import java.util.Optional;

public interface CategoryCommandService {
    Long handle(CreateCategoryCommand command);
    Optional<Category> handle(UpdateCategoryCommand command);
}
