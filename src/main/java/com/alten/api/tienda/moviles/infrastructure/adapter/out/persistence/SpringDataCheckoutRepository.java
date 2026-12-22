package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataCheckoutRepository
        extends MongoRepository<CheckoutDocument, String> {
}
