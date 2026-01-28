package com.example.graphqlproductslogic.products.interfaces.rest.transform;

import com.example.graphqlproductslogic.products.domain.model.entities.ProductImage;
import com.example.graphqlproductslogic.products.interfaces.rest.resources.ProductImageResource;

public class ProductImageResourceFromEntityAssembler {

    public static ProductImageResource toResourceFromEntity(ProductImage entity) {
        return new ProductImageResource(
            entity.getId(),
            entity.getProductId(),
            entity.getUrl(),
            entity.getIsPrimary(),
            entity.getCreatedAt()
        );
    }
}
