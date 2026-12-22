
package com.alten.api.tienda.moviles.domain.model;

import java.math.BigDecimal;

public class SimilarProduct {

    private final String id;
    private final String brand;
    private final String name;
    private final BigDecimal basePrice;
    private final String imageUrl;

    public SimilarProduct(
            String id,
            String brand,
            String name,
            BigDecimal basePrice,
            String imageUrl
    ) {
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.basePrice = basePrice;
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
