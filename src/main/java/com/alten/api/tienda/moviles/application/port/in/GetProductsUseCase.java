package com.alten.api.tienda.moviles.application.port.in;

import com.alten.api.tienda.moviles.domain.model.Product;

import java.util.List;

public interface GetProductsUseCase {

    List<Product> getProducts(String search, Integer limit, Integer offset);
}