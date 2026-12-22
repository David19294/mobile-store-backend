package com.alten.api.tienda.moviles.application.port.out;

import com.alten.api.tienda.moviles.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {

    List<Product> findProducts(String search, Integer limit, Integer offset);

    Optional<Product> findProductById(String id);

    List<Product> findProductsByIds(List<String> ids);
}
