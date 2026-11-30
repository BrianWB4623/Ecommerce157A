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
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;

    public CheckoutController(CustomerRepository customerRepository,
            ShippingRepository shippingRepository,
            CartRepository cartRepository,
            OrderRepository orderRepository,
            OrderDetailsRepository orderDetailsRepository) {
        this.customerRepository = customerRepository;
        this.shippingRepository = shippingRepository;
        this.cartRepository = cartRepository;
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

        shippingRepository.saveForCustomer(customerId,
            new Shipping(null, address, null, city, state, "United States", zipCode));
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
            Status.UNFULFILLED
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
        model.addAttribute("cartItems", List.of());
        model.addAttribute("subtotal", BigDecimal.ZERO);
        model.addAttribute("shipping", BigDecimal.ZERO);
        model.addAttribute("tax", BigDecimal.ZERO);
        model.addAttribute("total", BigDecimal.ZERO);
        model.addAttribute("customer", customerRepository.findById(customerId).orElse(null));
        model.addAttribute("shippingAddress", shippingRepository.findByCustomerId(customerId).orElse(null));
        return "checkout";
    }
}
