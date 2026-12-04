package cs157a.ecommerce157a;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;
    private final CustomerRepository customerRepository;
    private final ShippingRepository shippingRepository;
    private final ReviewsRepository reviewsRepository;

    public PageController(ProductRepository productRepository,
            InventoryRepository inventoryRepository,
            OrderRepository orderRepository,
            OrderDetailsRepository orderDetailsRepository,
            CustomerRepository customerRepository,
            ShippingRepository shippingRepository,
            ReviewsRepository reviewsRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
        this.orderDetailsRepository = orderDetailsRepository;
        this.customerRepository = customerRepository;
        this.shippingRepository = shippingRepository;
        this.reviewsRepository = reviewsRepository;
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

    @GetMapping("/orders/{orderId}")
    public String customerOrderDetails(
            @PathVariable Integer orderId,
            Model model,
            HttpSession session) {
        Integer customerId = (Integer) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/";
        }

        var order = orderRepository.findById(orderId);
        if (order.isEmpty() || !customerId.equals(order.get().customerId())) {
            return "redirect:/orders";
        }

        model.addAttribute("orderId", orderId);
        model.addAttribute("shipping",
            shippingRepository.findById(order.get().shippingId()).orElse(null));
        model.addAttribute("orderDetails", orderDetailsRepository.findByOrderId(orderId));
        return "customer-order-details";
    }

    @PostMapping("/reviews/create")
    public String createReview(
            @RequestParam Integer productId,
            @RequestParam Integer rating,
            @RequestParam String comment,
            HttpSession session) {
        Integer customerId = (Integer) session.getAttribute("customerId");
        if (customerId == null) {
            return "redirect:/";
        }

        if (productRepository.findById(productId).isEmpty()
                || rating == null || rating < 1 || rating > 5
                || comment == null || comment.isBlank()) {
            return "redirect:/product-details?id=" + productId;
        }

        reviewsRepository.save(new Reviews(
            customerId,
            productId,
            rating,
            comment.trim()));
        return "redirect:/product-details?id=" + productId;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("totalProducts", productRepository.countProducts());
        model.addAttribute("lowStockItems", inventoryRepository.findLowStockForAdmin());
        model.addAttribute("pendingOrders", orderRepository.countByStatus(Status.PENDING));
        model.addAttribute("totalRevenue", orderRepository.totalRevenue());
        model.addAttribute("recentOrders",
            orderRepository.findPlacedSince(LocalDateTime.now().minusDays(7)));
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

    @GetMapping("/admin/orders/{orderId}")
    public String adminOrderDetails(
            @PathVariable Integer orderId,
            Model model) {
        var order = orderRepository.findById(orderId);
        if (order.isEmpty()) {
            return "redirect:/admin/orders";
        }

        model.addAttribute("orderId", orderId);
        model.addAttribute("customer",
            customerRepository.findById(order.get().customerId()).orElse(null));
        model.addAttribute("shipping",
            shippingRepository.findById(order.get().shippingId()).orElse(null));
        model.addAttribute("orderDetails", orderDetailsRepository.findByOrderId(orderId));
        return "admin-order-details";
    }

    @PostMapping("/admin/orders/update")
    public String updateOrderStatus(
            @RequestParam Integer orderId,
            @RequestParam Status status) {
        orderRepository.updateStatus(orderId, status);
        return "redirect:/admin/orders";
    }

    @GetMapping("/admin/inventory")
    public String adminInventory(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "none") String sort,
            Model model) {
        String selectedSort = switch (sort) {
            case "asc", "desc" -> sort;
            default -> "none";
        };

        model.addAttribute("inventoryItems",
            inventoryRepository.findAllForAdmin(search, selectedSort));
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("search", search);
        model.addAttribute("sort", selectedSort);
        return "admin-inventory";
    }
}
