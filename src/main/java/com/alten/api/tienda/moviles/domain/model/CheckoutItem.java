package com.alten.api.tienda.moviles.domain.model;

public class CheckoutItem {

    private final String id;
    private final String colorName;
    private final String storageCapacity;

    public CheckoutItem(String id, String colorName, String storageCapacity) {
        this.id = id;
        this.colorName = colorName;
        this.storageCapacity = storageCapacity;
    }

    public String getId() {
        return id;
    }

    public String getColorName() {
        return colorName;
    }

    public String getStorageCapacity() {
        return storageCapacity;
    }
}
