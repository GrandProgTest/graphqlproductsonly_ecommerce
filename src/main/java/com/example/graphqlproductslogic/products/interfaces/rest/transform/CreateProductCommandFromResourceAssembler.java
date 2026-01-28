package com.example.graphqlproductslogic.products.interfaces.rest.transform;

import com.example.graphqlproductslogic.products.domain.model.commands.CreateProductCommand;
import com.example.graphqlproductslogic.products.interfaces.rest.resources.CreateProductResource;

public class CreateProductCommandFromResourceAssembler {

    public static CreateProductCommand toCommandFromResource(CreateProductResource resource) {
        return new CreateProductCommand(
            resource.name(),
            resource.description(),
            resource.price(),
            resource.stock(),
            resource.categoryIds(),
            resource.createdByUserId()
        );
    }
}
