package cs157a.ecommerce157a;

import java.io.IOException;
import java.math.BigDecimal;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AddProductController {

    private final ProductRepository productRepository;

    public AddProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping("/admin/products/new")
    public String createProduct(
        @RequestParam String name,
        @RequestParam(required = false) String manf,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String description,
        @RequestParam(required = false) MultipartFile image,
        @RequestParam BigDecimal price,
        Model model
    ) {
        if (name.isBlank() || price.signum() < 0) {
            model.addAttribute("productMessage", "Enter a product name and a non-negative price.");
            return "admin-product-form";
        }

        try {
            byte[] imageBytes = image == null || image.isEmpty() ? null : image.getBytes();
            productRepository.insert(new Product(
                null, name, manf, category, description, imageBytes, price
            ));
            model.addAttribute("productMessage", "Product successfully added.");
        } catch (IOException | DataAccessException exception) {
            String databaseMessage = exception instanceof DataAccessException dataAccessException
                ? dataAccessException.getMostSpecificCause().getMessage()
                : exception.getMessage();
            model.addAttribute(
                "productMessage",
                "The product could not be added: " + databaseMessage
            );
        }

        return "admin-product-form";
    }
}
