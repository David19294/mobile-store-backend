
package com.alten.api.tienda.moviles.domain.model;

import java.math.BigDecimal;
import java.util.List;

public class Product {

    private final String id;
    private final String name;
    private final String brand;
    private final String description;
    private final BigDecimal basePrice;
    private final BigDecimal rating;
    private final ProductSpecs specs;
    private final List<ProductColor> colorOptions;
    private final List<ProductStorage> storageOptions;
    private final List<SimilarProduct> similarProducts;
    private final String imageUrl;

    public Product(
            String id,
            String name,
            String brand,
            String description,
            BigDecimal basePrice,
            BigDecimal rating,
            ProductSpecs specs,
            List<ProductColor> colorOptions,
            List<ProductStorage> storageOptions,
            List<SimilarProduct> similarProducts,
            String imageUrl
    ) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.basePrice = basePrice;
        this.rating = rating;
        this.specs = specs;
        this.colorOptions = colorOptions;
        this.storageOptions = storageOptions;
        this.similarProducts = similarProducts;
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public ProductSpecs getSpecs() {
        return specs;
    }

    public List<ProductColor> getColorOptions() {
        return colorOptions;
    }

    public List<ProductStorage> getStorageOptions() {
        return storageOptions;
    }

    public List<SimilarProduct> getSimilarProducts() {
        return similarProducts;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
