package cs157a.ecommerce157a;

import org.junit.jupiter.api.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;
import org.junit.jupiter.api.extension.*;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTests {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductController controller;

    @Test
    void getProductsReturnsProductsFromRepository() {
        List<Product> products = List.of(
                new Product(
                        1,
                        "Test Product",
                        "Test Manufacturer",
                        "Electronics",
                        "Test description",
                        null,
                        new BigDecimal("19.99")
                )
        );

        when(repository.findAll()).thenReturn(products);

        List<Product> result = controller.getProducts();

        assertEquals(products, result);
        verify(repository).findAll();
    }
}
