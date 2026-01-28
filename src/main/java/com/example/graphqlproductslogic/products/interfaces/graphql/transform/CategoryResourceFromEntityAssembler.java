package com.example.graphqlproductslogic.products.interfaces.graphql.transform;

import com.example.graphqlproductslogic.products.domain.model.entities.Category;
import com.example.graphqlproductslogic.products.interfaces.graphql.resources.CategoryResource;

public class CategoryResourceFromEntityAssembler {

    public static CategoryResource toResourceFromEntity(Category entity) {
        return new CategoryResource(
            entity.getId(),
            entity.getName(),
            entity.getCreatedAt()
        );
    }
}
