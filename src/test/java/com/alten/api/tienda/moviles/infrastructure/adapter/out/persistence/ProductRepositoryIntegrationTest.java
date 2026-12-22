
package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = com.alten.api.tienda.moviles.ApiTiendaMovilesApplication.class)
class ProductRepositoryIntegrationTest {

    @Autowired
    private ProductRepositoryAdapter productRepositoryAdapter;

    @Test
    void findProductsShouldReturnProductsFromMongoDB() {
        List<Product> products =
                productRepositoryAdapter.findProducts(null, 10, 0);

        assertNotNull(products);
    }

    @Test
    void findProductsShouldRespectLimit() {
        List<Product> products =
                productRepositoryAdapter.findProducts(null, 2, 0);

        assertTrue(products.size() <= 2);
    }

    @Test
    void findProductByIdShouldReturnEmptyWhenProductDoesNotExist() {
        Optional<Product> product =
                productRepositoryAdapter.findProductById(
                        "producto-que-no-existe-123456"
                );

        assertTrue(product.isEmpty());
    }

    @Test
    void findProductByIdShouldReturnStorageOptionsWithPrices() {
        Optional<Product> optionalProduct =
                productRepositoryAdapter.findProductById("apple-iphone-13");

        assertTrue(optionalProduct.isPresent());

        Product product = optionalProduct.get();

        assertEquals(3, product.getStorageOptions().size());

        assertEquals(
                new java.math.BigDecimal("529.00"),
                product.getStorageOptions().get(0).getPrice()
        );
        assertEquals(
                new java.math.BigDecimal("579.00"),
                product.getStorageOptions().get(1).getPrice()
        );
        assertEquals(
                new java.math.BigDecimal("649.00"),
                product.getStorageOptions().get(2).getPrice()
        );
    }

    @Test
    void findProductsShouldFindProductWhenSearchingByBrandAndName() {
        List<Product> products =
                productRepositoryAdapter.findProducts("google pixel", 500, 0);

        assertTrue(
                products.stream().anyMatch(
                        product -> "google-pixel-8".equals(product.getId())
                ),
                "La búsqueda 'google pixel' debería encontrar Google Pixel 8"
        );
    }

    @Test
    void findProductsShouldFindProductsByBrand() {
        List<Product> products =
                productRepositoryAdapter.findProducts("google", 500, 0);

        assertTrue(products.stream().anyMatch(
                product -> "google-pixel-8".equals(product.getId())
        ));
    }

    @Test
    void findProductsShouldFindProductsByName() {
        List<Product> products =
                productRepositoryAdapter.findProducts("pixel", 500, 0);

        assertTrue(products.stream().anyMatch(
                product -> "google-pixel-8".equals(product.getId())
        ));
    }

    @Test
    void findProductsShouldIgnoreCaseAndRepeatedSpaces() {
        List<Product> products =
                productRepositoryAdapter.findProducts("  GOOGLE   PIXEL  ", 500, 0);

        assertTrue(products.stream().anyMatch(
                product -> "google-pixel-8".equals(product.getId())
        ));
    }


    @Test
    void findProductsShouldReturnEmptyWhenSearchHasNoMatches() {
        List<Product> products =
                productRepositoryAdapter.findProducts(
                        "producto inexistente xyz123", 10, 0
                );

        assertTrue(products.isEmpty());
    }

    @Test
    void findProductsShouldRequireAllSearchTerms() {
        List<Product> products =
                productRepositoryAdapter.findProducts("google pixel 8", 500, 0);

        assertTrue(products.stream().anyMatch(
                product -> "google-pixel-8".equals(product.getId())
        ));

        assertFalse(products.stream().anyMatch(
                product -> "google-pixel-7".equals(product.getId())
        ));
    }



    @Test
    void findProductsShouldRespectOffset() {
        List<Product> firstProducts =
                productRepositoryAdapter.findProducts(null, 2, 0);

        List<Product> nextProducts =
                productRepositoryAdapter.findProducts(null, 2, 2);

        assertNotNull(firstProducts);
        assertNotNull(nextProducts);

        if (firstProducts.size() == 2 && nextProducts.size() == 2) {
            Set<String> firstIds = new HashSet<>(
                    firstProducts.stream().map(Product::getId).toList()
            );

            Set<String> nextIds = new HashSet<>(
                    nextProducts.stream().map(Product::getId).toList()
            );

            assertTrue(
                    java.util.Collections.disjoint(firstIds, nextIds),
                    "Las páginas no deberían contener los mismos productos"
            );
        }
    }
}
