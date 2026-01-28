package com.example.graphqlproductslogic.products.interfaces.graphql.transform;

import com.example.graphqlproductslogic.products.domain.model.aggregates.Product;
import com.example.graphqlproductslogic.products.interfaces.graphql.resources.ProductResource;

public class ProductResourceFromEntityAssembler {

    public static ProductResource toResourceFromEntity(Product entity) {
        return new ProductResource(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getPriceAmount(),
            entity.getStock(),
            entity.getIsActive(),
            entity.getCategoryIds(),
            entity.getCreatedByUserId()
        );
    }
}
