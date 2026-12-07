package cs157a.ecommerce157a;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.transaction.annotation.Transactional;

@Controller
public class CheckoutController {

    private final CustomerRepository customerRepository;
    private final ShippingRepository shippingRepository;
    private final CartRepository cartRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;

    public CheckoutController(CustomerRepository customerRepository,
            ShippingRepository shippingRepository,
            CartRepository cartRepository,
            InventoryRepository inventoryRepository,
            OrderRepository orderRepository,
            OrderDetailsRepository orderDetailsRepository) {
        this.customerRepository = customerRepository;
        this.shippingRepository = shippingRepository;
        this.cartRepository = cartRepository;
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
        this.orderDetailsRepository = orderDetailsRepository;
    }

    @GetMapping("/checkout")
    public String checkout(Model model, HttpSession session) {
        Integer customerId = (Integer) session.getAttribute("customerId");
        if (customerId == null) return "redirect:/";

        var customer = customerRepository.findById(customerId).orElse(null);
        var shipping = shippingRepository.findByCustomerId(customerId).orElse(null);
        var cartItems = cartRepository.findByCustomerId(customerId);
        BigDecimal subtotal = cartItems.stream()
            .map(CartItem::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("customer", customer);
        model.addAttribute("shippingAddress", shipping);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("shipping", BigDecimal.ZERO);
        model.addAttribute("tax", BigDecimal.ZERO);
        model.addAttribute("total", subtotal);
        return "checkout";
    }

    @PostMapping("/checkout/place-order")
    @Transactional
    public String placeOrder(
        @RequestParam String address,
        @RequestParam(required = false, defaultValue = "") String address2,
        @RequestParam String city,
        @RequestParam String state,
        @RequestParam String zipCode,
        Model model,
        HttpSession session
    ) {
        Integer customerId = (Integer) session.getAttribute("customerId");
        if (customerId == null) return "redirect:/";

        var cartItems = cartRepository.findByCustomerId(customerId);
        if (cartItems.isEmpty()) return "redirect:/cart";

        for (CartItem item : cartItems) {
            int stockQuantity = inventoryRepository
                .findQuantityByProductId(item.product().productId())
                .orElse(0);
            if (stockQuantity < item.quantity()) {
                model.addAttribute(
                    "stockMessage",
                    "Not enough stock for " + item.product().name()
                        + ". Only " + stockQuantity + " left."
                );
                populateCheckoutModel(
                    model,
                    customerId,
                    cartItems,
                    shippingRepository.findByCustomerId(customerId).orElse(null)
                );
                return "checkout";
            }
        }

        shippingRepository.saveForCustomer(customerId,
            new Shipping(null, address, address2, city, state, "United States", zipCode));
        Integer shippingId = shippingRepository.findByCustomerId(customerId)
            .orElseThrow()
            .shippingId();

        BigDecimal total = cartItems.stream()
            .map(CartItem::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        int orderId = orderRepository.insert(new Order(
            customerId,
            shippingId,
            LocalDateTime.now(),
            total,
            Status.PENDING
        ));

        for (CartItem item : cartItems) {
            orderDetailsRepository.insert(new OrderDetails(
                orderId,
                item.product().productId(),
                item.quantity(),
                item.product().price()
            ));
        }

        cartRepository.clear(customerId);
        model.addAttribute("orderMessage", "Order #" + orderId + " placed successfully.");
        populateCheckoutModel(model, customerId, cartItems,
            shippingRepository.findByCustomerId(customerId).orElse(null));
        return "checkout";
    }

    private void populateCheckoutModel(
        Model model,
        Integer customerId,
        List<CartItem> cartItems,
        Shipping shippingAddress
    ) {
        BigDecimal subtotal = cartItems.stream()
            .map(CartItem::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("customer", customerRepository.findById(customerId).orElse(null));
        model.addAttribute("shippingAddress", shippingAddress);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("shipping", BigDecimal.ZERO);
        model.addAttribute("tax", BigDecimal.ZERO);
        model.addAttribute("total", subtotal);
    }
}
