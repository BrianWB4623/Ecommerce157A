package cs157a.ecommerce157a;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final EmployeeRepository employeeRepository;

    public HomeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/employee/login")
    public String employeeLogin() {
        return "employee-login";
    }

    @PostMapping("/employee/login")
    public String employeeLogin(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {
        var employeeId = employeeRepository.findEmployeeId(email, password);
        if (employeeId.isPresent()) {
            session.setAttribute("employeeId", employeeId.get());
            return "redirect:/admin";
        }

        model.addAttribute("loginMessage", "Invalid employee email or password.");
        return "employee-login";
    }
}
