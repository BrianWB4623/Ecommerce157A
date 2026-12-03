package cs157a.ecommerce157a;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    private final CustomerRepository customerRepository;

    public LoginController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {
        var customerId = customerRepository.findCustomerId(email, password);
        if (customerId.isPresent()) {
            session.setAttribute("customerId", customerId.get());
            return "redirect:/shop";
        }

        model.addAttribute("loginMessage", "Invalid email or password.");
        model.addAttribute("submittedEmail", email);
        return "home";
    }
}
