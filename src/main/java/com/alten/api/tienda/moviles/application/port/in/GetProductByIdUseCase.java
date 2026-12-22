package com.alten.api.tienda.moviles.application.port.in;

import com.alten.api.tienda.moviles.domain.model.Product;

import java.util.Optional;

public interface GetProductByIdUseCase {

    Optional<Product> getProductById(String id);
}