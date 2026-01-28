package com.example.graphqlproductslogic.products.interfaces.rest.transform;

import com.example.graphqlproductslogic.products.domain.model.entities.ProductLike;
import com.example.graphqlproductslogic.products.interfaces.rest.resources.ProductLikeResource;

public class ProductLikeResourceFromEntityAssembler {

    public static ProductLikeResource toResourceFromEntity(ProductLike entity) {
        return new ProductLikeResource(
            entity.getUserId(),
            entity.getProductId(),
            entity.getLikedAt()
        );
    }
}
