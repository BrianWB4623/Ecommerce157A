package cs157a.ecommerce157a;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccountController {

    private final CustomerRepository customerRepository;

    public AccountController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/create-account")
    public String createAccount() {
        return "create-account";
    }

    @PostMapping("/create-account")
    public String submitAccount(@RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String phone,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {
            
            if (!password.equals(confirmPassword)) {
                model.addAttribute("accountMessage", "Passwords do not match.");
                return "create-account";
            }

            if (customerRepository.emailExists(email)) {
                model.addAttribute("accountMessage", "That email is already registered to an account.");
                return "create-account";
            }

            customerRepository.insert(
                firstName,
                lastName,
                phone,
                email,
                password
            );

            model.addAttribute("accountMessage", "Account created successfully.");
            return "create-account";
        
        }
    }



