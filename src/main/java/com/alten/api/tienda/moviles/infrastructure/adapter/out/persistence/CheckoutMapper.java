package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.domain.model.Checkout;
import com.alten.api.tienda.moviles.domain.model.CheckoutItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CheckoutMapper {

    CheckoutDocument toDocument(Checkout checkout);

    Checkout toDomain(CheckoutDocument document);

    CheckoutDocument.CheckoutItemDocument toDocument(CheckoutItem item);

    CheckoutItem toDomain(CheckoutDocument.CheckoutItemDocument document);
}
