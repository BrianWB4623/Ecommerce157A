package cs157a.ecommerce157a;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;

    public PageController(ProductRepository productRepository,
            InventoryRepository inventoryRepository,
            OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders")
    public String orders(Model model, HttpSession session) {
        Integer customerId = (Integer) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/";
        }

        model.addAttribute("orders", orderRepository.findByCustomerId(customerId));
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
    public String adminOrders(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "admin-orders";
    }

    @GetMapping("/admin/inventory")
    public String adminInventory(Model model) {
        model.addAttribute("inventoryItems", inventoryRepository.findAllForAdmin());
        model.addAttribute("products", productRepository.findAll());
        return "admin-inventory";
    }
}
