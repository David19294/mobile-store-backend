package com.alten.api.tienda.moviles.infrastructure.adapter.in.web;

import com.alten.api.tienda.moviles.application.port.in.GetProductByIdUseCase;
import com.alten.api.tienda.moviles.application.port.in.GetProductsUseCase;
import com.alten.api.tienda.moviles.generated.api.ProductsApi;
import com.alten.api.tienda.moviles.generated.model.ProductEntity;
import com.alten.api.tienda.moviles.infrastructure.adapter.in.web.exception.ProductNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController implements ProductsApi {

    private final GetProductsUseCase getProductsUseCase;
    private final GetProductByIdUseCase getProductByIdUseCase;
    private final ProductApiMapper productApiMapper;

    public ProductController(
            GetProductsUseCase getProductsUseCase,
            GetProductByIdUseCase getProductByIdUseCase,
            ProductApiMapper productApiMapper) {
        this.getProductsUseCase = getProductsUseCase;
        this.getProductByIdUseCase = getProductByIdUseCase;
        this.productApiMapper = productApiMapper;
    }

    @Override
    @SuppressWarnings("deprecation")
    public ResponseEntity<List<ProductEntity>> getProducts(
            @Nullable String search, Integer limit, Integer offset) {

        if (limit != null && (limit < 1 || limit > 500)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "limit must be between 1 and 500");
        }
        if (offset != null && offset < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "offset must be zero or greater");
        }

        List<ProductEntity> products = this.getProductsUseCase
                .getProducts(search, limit, offset)
                .stream()
                .map(this.productApiMapper::toProductEntity)
                .toList();

        return ResponseEntity.ok(products);
    }

    @Override
    public ResponseEntity<ProductEntity> getProductById(String id) {
        return this.getProductByIdUseCase.getProductById(id)
                .map(this.productApiMapper::toProductEntity)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
