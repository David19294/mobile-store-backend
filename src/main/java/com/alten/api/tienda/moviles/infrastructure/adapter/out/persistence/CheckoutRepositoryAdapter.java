package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.application.port.out.CheckoutRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Checkout;
import org.springframework.stereotype.Component;

@Component
public class CheckoutRepositoryAdapter implements CheckoutRepositoryPort {

    private final SpringDataCheckoutRepository repository;
    private final CheckoutMapper mapper;

    public CheckoutRepositoryAdapter(
            SpringDataCheckoutRepository repository,
            CheckoutMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Checkout save(Checkout checkout) {
        CheckoutDocument document = this.mapper.toDocument(checkout);
        CheckoutDocument savedDocument = this.repository.save(document);

        return this.mapper.toDomain(savedDocument);
    }
}
