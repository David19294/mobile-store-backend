
package com.alten.api.tienda.moviles.domain.model;

import java.math.BigDecimal;

public class ProductStorage {

    private final String capacity;
    private final BigDecimal price;

    public ProductStorage(String capacity, BigDecimal price) {
        this.capacity = capacity;
        this.price = price;
    }

    public String getCapacity() {
        return capacity;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
