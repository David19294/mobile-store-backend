package com.alten.api.tienda.moviles.application.service;

import com.alten.api.tienda.moviles.application.port.in.GetProductByIdUseCase;
import com.alten.api.tienda.moviles.application.port.in.GetProductsUseCase;
import com.alten.api.tienda.moviles.application.port.out.ProductRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements GetProductsUseCase, GetProductByIdUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public ProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public List<Product> getProducts(String search, Integer limit, Integer offset) {
        return this.productRepositoryPort.findProducts(search, limit, offset);
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return this.productRepositoryPort.findProductById(id);
    }
}
