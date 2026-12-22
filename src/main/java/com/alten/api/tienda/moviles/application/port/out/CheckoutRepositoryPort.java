package com.alten.api.tienda.moviles.application.port.out;

import com.alten.api.tienda.moviles.domain.model.Checkout;

public interface CheckoutRepositoryPort {

    Checkout save(Checkout checkout);
}
