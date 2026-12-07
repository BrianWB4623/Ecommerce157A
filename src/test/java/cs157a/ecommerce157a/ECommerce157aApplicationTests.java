package cs157a.ecommerce157a;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ECommerce157aApplicationTests {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void productsLoadedFromDB() {
        assertTrue(productRepository.findAll().size() >= 15);
    }

    @Test
    void inventoryLoadedFromDB() {
        assertTrue(inventoryRepository.findAllForAdmin().size() >= 15);
    }
}
