package cs157a.ecommerce157a;

import java.io.IOException;
import java.math.BigDecimal;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class EditProductController {

    private final ProductRepository productRepository;

    public EditProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/admin/products/edit")
    public String editProduct(@RequestParam Integer id, Model model) {
        return productRepository.findById(id)
            .map(product -> {
                model.addAttribute("product", product);
                return "admin-edit-product";
            })
            .orElse("redirect:/admin/products");
    }

    @PostMapping("/admin/products/edit")
    public String updateProduct(
        @RequestParam Integer productId,
        @RequestParam String name,
        @RequestParam(required = false) String manf,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String description,
        @RequestParam(required = false) MultipartFile image,
        @RequestParam BigDecimal price,
        Model model
    ) {
        Product existing = productRepository.findById(productId).orElse(null);
        if (existing == null) {
            return "redirect:/admin/products";
        }

        if (name.isBlank() || price.signum() < 0) {
            model.addAttribute("product", existing);
            model.addAttribute("productMessage", "Enter a product name and a non-negative price.");
            return "admin-edit-product";
        }

        try {
            byte[] imageBytes = image == null || image.isEmpty()
                ? existing.image()
                : image.getBytes();

            productRepository.update(new Product(
                productId, name, manf, category, description, imageBytes, price
            ));
            model.addAttribute("product", productRepository.findById(productId).orElse(existing));
            model.addAttribute("productMessage", "Product successfully updated.");
        } catch (IOException | DataAccessException exception) {
            String databaseMessage = exception instanceof DataAccessException dataAccessException
                ? dataAccessException.getMostSpecificCause().getMessage()
                : exception.getMessage();
            model.addAttribute("product", existing);
            model.addAttribute("productMessage", "The product could not be updated: " + databaseMessage);
        }

        return "admin-edit-product";
    }
}
