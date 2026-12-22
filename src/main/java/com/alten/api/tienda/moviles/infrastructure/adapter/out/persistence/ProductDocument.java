
package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Document(collection = "products")
public class ProductDocument {

    @Id
    private String id;

    private String brand;
    private String name;
    private String description;
    private BigDecimal basePrice;
    private BigDecimal rating;
    private ProductSpecsDocument specs;
    private List<ProductColorDocument> colorOptions = new ArrayList<>();
    private List<ProductStorageDocument> storageOptions = new ArrayList<>();
    private List<SimilarProductDocument> similarProducts = new ArrayList<>();
    private String imageUrl;

@Getter
@Setter
    public static class ProductSpecsDocument {
        private String screen;
        private String resolution;
        private String processor;
        private String mainCamera;
        private String selfieCamera;
        private String battery;
        private String os;
        private String screenRefreshRate;
    }

@Getter
@Setter
    public static class ProductColorDocument {
        private String name;
        private String hexCode;
        private String imageUrl;
    }

    @Getter
    @Setter
    public static class ProductStorageDocument {
        private String capacity;
        private BigDecimal price;
    }

@Getter
@Setter
    public static class SimilarProductDocument {
        @Field("id")
        private String id;
        private String brand;
        private String name;
        private BigDecimal basePrice;
        private String imageUrl;
    }
}
