package cs157a.ecommerce157a;

import jakarta.servlet.http.HttpSession;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccountDetailsController {

    private final CustomerRepository customerRepository;
    private final ShippingRepository shippingRepository;

    public AccountDetailsController(CustomerRepository customerRepository,
            ShippingRepository shippingRepository) {
        this.customerRepository = customerRepository;
        this.shippingRepository = shippingRepository;
    }

    @GetMapping("/account-details")
    public String accountDetails(Model model, HttpSession session) {
        Integer customerId = customerId(session);
        if (customerId == null) return "redirect:/";

        model.addAttribute("customer", customerRepository.findById(customerId).orElse(null));
        return "account-details";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @PostMapping("/account-details")
    public String updateAccount(
        @RequestParam String firstName,
        @RequestParam String lastName,
        @RequestParam String phone,
        @RequestParam String email,
        Model model,
        HttpSession session
    ) {
        Integer customerId = customerId(session);
        if (customerId == null) return "redirect:/";

        try {
            customerRepository.updateProfile(customerId, firstName, lastName, phone, email);
            model.addAttribute("accountMessage", "Account details updated.");
        } catch (DataAccessException exception) {
            model.addAttribute("accountMessage", "The account could not be updated.");
        }
        model.addAttribute("customer", customerRepository.findById(customerId).orElse(null));
        return "account-details";
    }

    @GetMapping("/shipping-address")
    public String shippingAddress(Model model, HttpSession session) {
        Integer customerId = customerId(session);
        if (customerId == null) return "redirect:/";

        model.addAttribute("shipping", shippingRepository.findByCustomerId(customerId).orElse(null));
        return "shipping-address";
    }

    @PostMapping("/shipping-address")
    public String saveShipping(
        @RequestParam String address1,
        @RequestParam(required = false) String address2,
        @RequestParam String city,
        @RequestParam(required = false) String province,
        @RequestParam String country,
        @RequestParam String zipCode,
        Model model,
        HttpSession session
    ) {
        Integer customerId = customerId(session);
        if (customerId == null) return "redirect:/";

        shippingRepository.saveForCustomer(customerId,
            new Shipping(null, address1, address2, city, province, country, zipCode));
        model.addAttribute("shippingMessage", "Shipping address saved.");
        model.addAttribute("shipping", shippingRepository.findByCustomerId(customerId).orElse(null));
        return "shipping-address";
    }

    private Integer customerId(HttpSession session) {
        return (Integer) session.getAttribute("customerId");
    }
}
