package com.example.graphqlproductslogic.products.interfaces.graphql.transform;

import com.example.graphqlproductslogic.products.domain.model.commands.UpdateProductCommand;
import com.example.graphqlproductslogic.products.interfaces.graphql.resources.UpdateProductInput;

public class UpdateProductCommandFromInputAssembler {

    public static UpdateProductCommand toCommandFromInput(Long productId, UpdateProductInput input) {
        return new UpdateProductCommand(
            productId,
            input.name(),
            input.description(),
            input.price(),
            input.stock()
        );
    }
}
