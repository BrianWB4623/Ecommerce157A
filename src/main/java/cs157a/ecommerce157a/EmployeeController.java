package cs157a.ecommerce157a;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    public record CreateEmployeeRequest(
        String firstName,
        String lastName,
        String password,
        String email,
        BigDecimal salary
    ) {}

    @GetMapping
    public List<EmployeeRepository.EmployeeSummary> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeRepository.EmployeeSummary> findById(
            @PathVariable("employeeId") Integer employeeId) {

        ApiChecks.id(employeeId, "employeeId");

        return ResponseEntity.of(repository.findById(employeeId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Integer> create(
        @RequestBody CreateEmployeeRequest request) {

        ApiChecks.text(request.firstName(), "firstName", 128, true);
        ApiChecks.text(request.lastName(), "lastName", 128, false);
        ApiChecks.text(request.password(), "password", 128, true);
        ApiChecks.text(request.email(), "email", 256, true);
        ApiChecks.money(request.salary(), "salary");

        Employee employee = new Employee(
            null,
            request.firstName(),
            request.lastName(),
            request.password(),
            request.email(),
            request.salary()
        );

        int employeeId = repository.insert(employee);

        return Map.of("employeeId", employeeId);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable("employeeId") Integer employeeId) {

        ApiChecks.id(employeeId, "employeeId");

        int deleted = repository.deleteById(employeeId);

        if (deleted == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}