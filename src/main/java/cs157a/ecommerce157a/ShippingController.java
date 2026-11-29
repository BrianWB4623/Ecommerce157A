package cs157a.ecommerce157a;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {
    private final ShippingRepository repository;

    public ShippingController(ShippingRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Shipping> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shipping> findById(
        @PathVariable("id") Integer id) {
        return ResponseEntity.of(repository.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Integer> create(@RequestBody Shipping value) {
        ApiChecks.text(value.address1(), "address1", 120, true);
        ApiChecks.text(value.address2(), "address2", 120, false);
        ApiChecks.text(value.city(), "city", 120, true);
        ApiChecks.text(value.province(), "province", 60, false);
        ApiChecks.text(value.country(), "country", 60, true);
        ApiChecks.text(value.zipCode(), "zipCode", 10, true);
        return Map.of("shippingId", repository.insert(value));
    }
}
