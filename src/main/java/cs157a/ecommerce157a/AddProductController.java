package cs157a.ecommerce157a;

import java.io.IOException;
import java.math.BigDecimal;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AddProductController {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public AddProductController(ProductRepository productRepository,
            InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping("/shop")
    public String products(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "products";
    }

    @GetMapping("/product-details")
    public String productDetails() {
        return "product-details";
    }

    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

    @GetMapping("/orders")
    public String orders() {
        return "orders";
    }

    @GetMapping("/admin")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/admin/products")
    public String adminProducts(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "admin-products";
    }

    @GetMapping("/admin/products/new")
    public String newProduct() {
        return "admin-product-form";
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

    @GetMapping("/admin/orders")
    public String adminOrders() {
        return "admin-orders";
    }

    @GetMapping("/admin/inventory")
    public String adminInventory(Model model) {
        model.addAttribute("inventoryItems", inventoryRepository.findAllForAdmin());
        model.addAttribute("products", productRepository.findAll());
        return "admin-inventory";
    }

    @PostMapping("/admin/inventory/add")
    public String addInventory(
        @RequestParam Integer productId,
        @RequestParam Integer quantity
    ) {
        inventoryRepository.saveQuantity(productId, quantity);
        return "redirect:/admin/inventory";
    }

    @PostMapping("/admin/inventory/update")
    public String updateInventory(
        @RequestParam Integer productId,
        @RequestParam Integer inStockQuantity
    ) {
        inventoryRepository.saveQuantity(productId, inStockQuantity);
        return "redirect:/admin/inventory";
    }

}
