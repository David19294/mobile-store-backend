package com.alten.api.tienda.moviles.domain.model;

import java.time.LocalDateTime;
import java.util.List;

public class Checkout {

    private final String checkoutId;
    private final List<CheckoutItem> items;
    private final LocalDateTime createdAt;

    public Checkout(
            String checkoutId,
            List<CheckoutItem> items,
            LocalDateTime createdAt) {
        this.checkoutId = checkoutId;
        this.items = items;
        this.createdAt = createdAt;
    }

    public String getCheckoutId() {
        return checkoutId;
    }

    public List<CheckoutItem> getItems() {
        return items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
