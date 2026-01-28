package com.example.graphqlproductslogic.products.application.internal.queryservices;

import com.example.graphqlproductslogic.products.domain.model.aggregates.Product;
import com.example.graphqlproductslogic.products.domain.model.queries.*;
import com.example.graphqlproductslogic.products.domain.services.ProductQueryService;
import com.example.graphqlproductslogic.products.infrastructure.persistence.jpa.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductQueryServiceImpl implements ProductQueryService {

    private final ProductRepository productRepository;

    public ProductQueryServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Optional<Product> handle(GetProductByIdQuery query) {
        return productRepository.findById(query.productId());
    }

    @Override
    public List<Product> handle(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @Override
    public List<Product> handle(GetActiveProductsQuery query) {
        return productRepository.findByIsActive(true);
    }
}
