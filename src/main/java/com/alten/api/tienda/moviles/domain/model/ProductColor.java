
package com.alten.api.tienda.moviles.domain.model;

public class ProductColor {

    private final String name;
    private final String hexCode;
    private final String imageUrl;

    public ProductColor(String name, String hexCode, String imageUrl) {
        this.name = name;
        this.hexCode = hexCode;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public String getHexCode() {
        return hexCode;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
