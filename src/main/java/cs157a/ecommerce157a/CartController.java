package cs157a.ecommerce157a;

import java.math.BigDecimal;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {

    private final CartRepository cartRepository;

    public CartController(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @GetMapping("/cart")
    public String cart(Model model, HttpSession session) {
        Integer customerId = customerId(session);
        if (customerId == null) {
            return "redirect:/";
        }

        var cartItems = cartRepository.findByCustomerId(customerId);
        BigDecimal cartTotal = cartItems.stream()
            .map(CartItem::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", cartTotal);
        return "cart";
    }

    @PostMapping("/cart/add")
    public String add(
        @RequestParam Integer productId,
        @RequestParam Integer quantity,
        HttpSession session
    ) {
        Integer customerId = customerId(session);
        if (customerId == null) {
            return "redirect:/";
        }

        if (quantity > 0) {
            cartRepository.add(customerId, productId, quantity);
        }
        return "redirect:/cart";
    }

    @PostMapping("/cart/update")
    public String update(
        @RequestParam Integer productId,
        @RequestParam Integer quantity,
        HttpSession session
    ) {
        Integer customerId = customerId(session);
        if (customerId == null) {
            return "redirect:/";
        }

        if (quantity > 0) {
            cartRepository.update(customerId, productId, quantity);
        }
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String remove(@RequestParam Integer productId, HttpSession session) {
        Integer customerId = customerId(session);
        if (customerId == null) {
            return "redirect:/";
        }

        cartRepository.remove(customerId, productId);
        return "redirect:/cart";
    }

    private Integer customerId(HttpSession session) {
        return (Integer) session.getAttribute("customerId");
    }
}
