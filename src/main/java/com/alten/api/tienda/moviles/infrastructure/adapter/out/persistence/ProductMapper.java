
package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.domain.model.Product;
import com.alten.api.tienda.moviles.domain.model.ProductColor;
import com.alten.api.tienda.moviles.domain.model.ProductSpecs;
import com.alten.api.tienda.moviles.domain.model.ProductStorage;
import com.alten.api.tienda.moviles.domain.model.SimilarProduct;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toDomain(ProductDocument document);

    ProductSpecs toDomain(ProductDocument.ProductSpecsDocument document);

    ProductColor toDomain(ProductDocument.ProductColorDocument document);

    ProductStorage toDomain(ProductDocument.ProductStorageDocument document);

    SimilarProduct toDomain(ProductDocument.SimilarProductDocument document);
}
