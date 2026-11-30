package cs157a.ecommerce157a;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    public record CreateProductRequest(
        String name,
        String manf,
        String category,
        String description,
        byte[] image,
        BigDecimal price
    ) {}

    @GetMapping("/products")
    @ResponseBody
    public List<Product> getProducts() {
        return repository.findAll();
    }

    @GetMapping("/shop")
    public String products(Model model) {
        model.addAttribute("products", repository.findAll().stream()
            .map(product -> {
                byte[] image = product.image();
                String imageDataUrl = image == null
                    ? null
                    : "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(image);

                return new ShopProduct(
                    product.productId(),
                    product.name(),
                    product.description(),
                    product.price(),
                    imageDataUrl
                );
            })
            .toList());
        return "products";
    }

    @GetMapping("/product-details")
    public String productDetails(@RequestParam Integer id, Model model) {
        return repository.findById(id)
            .map(product -> {
                model.addAttribute("product", product);
                return "product-details";
            })
            .orElse("redirect:/shop");
    }

    @PostMapping("/products")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody CreateProductRequest request) {
        ApiChecks.text(request.name(), "name", 256, true);
        ApiChecks.text(request.manf(), "manf", 256, false);
        ApiChecks.text(request.category(), "category", 64, false);
        ApiChecks.money(request.price(), "price");

        Product product = new Product(
            null,
            request.name(),
            request.manf(),
            request.category(),
            request.description(),
            request.image(),
            request.price()
        );

        repository.insert(product);
    }

    @DeleteMapping("/products/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteProduct(
        @PathVariable("id") Integer id) {
            
        int deleted = repository.deleteById(id);

        if (deleted == 0) {
            return ResponseEntity.notFound().build();
        }

    return ResponseEntity.noContent().build();
    }

    @PostMapping("/admin/products/delete")
    public String deleteAdminProduct(@RequestParam Integer productId) {
        try {
            int deleted = repository.deleteById(productId);
            return deleted == 0
                ? "redirect:/admin/products?deleteError=Product+not+found"
                : "redirect:/admin/products";
        } catch (DataIntegrityViolationException exception) {
            return "redirect:/admin/products?deleteError=Product+is+used+by+an+existing+order+or+review";
        }
    }
}
