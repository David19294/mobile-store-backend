
package com.alten.api.tienda.moviles;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ApiTiendaMovilesApplicationTests {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    void contextLoads() {
        assertNotNull(mongoTemplate.getDb().getName());
    }

    @Test
    void shouldConnectToMongoDB() {
        assertNotNull(mongoTemplate.getDb().runCommand(
                new org.bson.Document("ping", 1)
        ));
    }
}
