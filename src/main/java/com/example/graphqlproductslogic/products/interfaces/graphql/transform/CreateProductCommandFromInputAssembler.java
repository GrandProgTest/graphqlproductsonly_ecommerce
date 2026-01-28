package com.example.graphqlproductslogic.products.interfaces.graphql.transform;

import com.example.graphqlproductslogic.products.domain.model.commands.CreateProductCommand;
import com.example.graphqlproductslogic.products.interfaces.graphql.resources.CreateProductInput;

public class CreateProductCommandFromInputAssembler {

    public static CreateProductCommand toCommandFromInput(CreateProductInput input) {
        return new CreateProductCommand(
            input.name(),
            input.description(),
            input.price(),
            input.stock(),
            input.categoryIds(),
            input.createdByUserId()
        );
    }
}
