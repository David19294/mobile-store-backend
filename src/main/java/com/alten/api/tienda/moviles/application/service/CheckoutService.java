package com.alten.api.tienda.moviles.application.service;

import com.alten.api.tienda.moviles.application.port.in.CreateCheckoutUseCase;
import com.alten.api.tienda.moviles.application.exception.CheckoutValidationException;
import com.alten.api.tienda.moviles.application.port.out.CheckoutRepositoryPort;
import com.alten.api.tienda.moviles.application.port.out.ProductRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Checkout;
import com.alten.api.tienda.moviles.domain.model.CheckoutItem;
import com.alten.api.tienda.moviles.domain.model.Product;
import com.alten.api.tienda.moviles.generated.model.CheckoutRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CheckoutService implements CreateCheckoutUseCase {

    private final CheckoutRepositoryPort checkoutRepositoryPort;
    private final ProductRepositoryPort productRepositoryPort;

    public CheckoutService(
            CheckoutRepositoryPort checkoutRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        this.checkoutRepositoryPort = checkoutRepositoryPort;
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public String createCheckout(CheckoutRequest checkoutRequest) {
        validateRequest(checkoutRequest);

        String checkoutId = UUID.randomUUID().toString();

        List<String> productIds = checkoutRequest.getItems().stream()
                .map(item -> item.getId()).distinct().toList();
        Map<String, Product> products = productRepositoryPort.findProductsByIds(productIds).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        var items = checkoutRequest.getItems().stream()
                .map(item -> toCheckoutItem(products, item.getId(), item.getColorName(), item.getStorageCapacity()))
                .toList();

        Checkout checkout = new Checkout(
                checkoutId,
                items,
                LocalDateTime.now());

        Checkout savedCheckout = this.checkoutRepositoryPort.save(checkout);

        return savedCheckout.getCheckoutId();
    }

    private CheckoutItem toCheckoutItem(Map<String, Product> products,
            String productId,
            String colorName,
            String storageCapacity) {

        Product product = products.get(productId);
        if (product == null) throw new CheckoutValidationException("Product not found: " + productId);

        boolean colorExists = safeList(product.getColorOptions()).stream()
                .anyMatch(color -> colorName.equalsIgnoreCase(color.getName()));
        if (!colorExists) {
            throw new CheckoutValidationException(
                    "Color not available for product " + productId + ": " + colorName);
        }

        boolean storageExists = safeList(product.getStorageOptions()).stream()
                .anyMatch(storage -> storageCapacity.equalsIgnoreCase(storage.getCapacity()));
        if (!storageExists) {
            throw new CheckoutValidationException(
                    "Storage not available for product " + productId + ": " + storageCapacity);
        }

        return new CheckoutItem(productId, colorName, storageCapacity);
    }

    private void validateRequest(CheckoutRequest checkoutRequest) {
        if (checkoutRequest == null
                || checkoutRequest.getItems() == null
                || checkoutRequest.getItems().isEmpty()) {
            throw new CheckoutValidationException("Checkout must contain at least one item");
        }

        checkoutRequest.getItems().forEach(item -> {
            if (item == null
                    || isBlank(item.getId())
                    || isBlank(item.getColorName())
                    || isBlank(item.getStorageCapacity())) {
                throw new CheckoutValidationException(
                        "Each checkout item requires product id, color and storage capacity");
            }
        });
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private <T> List<T> safeList(List<T> values) {
        return values == null ? List.of() : values;
    }
}
