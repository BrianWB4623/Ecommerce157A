package cs157a.ecommerce157a;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public PageController(ProductRepository productRepository,
            InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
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
    public String adminDashboard(Model model) {
        model.addAttribute("totalProducts", productRepository.countProducts());
        model.addAttribute("lowStockItems", inventoryRepository.findLowStockForAdmin());
        return "admin-dashboard";
    }

    @GetMapping("/admin/products")
    public String adminProducts(
            @RequestParam(required = false) String deleteError,
            Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("deleteError", deleteError);
        return "admin-products";
    }

    @GetMapping("/admin/products/new")
    public String newProduct() {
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
}
