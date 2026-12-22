package com.alten.api.tienda.moviles.infrastructure.adapter.in.web;

import com.alten.api.tienda.moviles.domain.model.Product;
import com.alten.api.tienda.moviles.generated.model.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductApiMapper {

    ProductEntity toProductEntity(Product product);
}