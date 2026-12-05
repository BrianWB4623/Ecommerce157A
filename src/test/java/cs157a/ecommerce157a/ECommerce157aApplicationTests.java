package cs157a.ecommerce157a;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
class ECommerce157aApplicationTests {
    @Autowired
    private ProductRepository productRepository;
    @Test
    void contextLoads() {
    }
    @Test
    void enoughProductsAreLoaded() {
        assertTrue(productRepository.findAll().size() >= 15);
    }
    @Autowired
    private InventoryRepository inventoryRepository;
    @Test
    void enoughInventoryRowsAreLoaded() {
        assertTrue(inventoryRepository.findAllForAdmin().size() >= 15);
    }

}
