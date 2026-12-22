package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Document(collection = "checkouts")
public class CheckoutDocument {

    @Id
    private String checkoutId;

    private List<CheckoutItemDocument> items = new ArrayList<>();

    private LocalDateTime createdAt;

    @Getter
    @Setter
    public static class CheckoutItemDocument {

        private String id;
        private String colorName;
        private String storageCapacity;
    }
}
