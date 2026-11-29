package cs157a.ecommerce157a;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<OrderRepository.StoredOrder> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderRepository.StoredOrder> findById(
        @PathVariable("orderId") Integer orderId) {
        return ResponseEntity.of(repository.findById(orderId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Integer> create(@RequestBody Order value) {
        ApiChecks.id(value.customerId(), "customerId");
        ApiChecks.id(value.shippingId(), "shippingId");
        ApiChecks.require(value.orderDate() != null, "orderDate is required");
        ApiChecks.require(value.orderStatus() != null, "orderStatus is required");
        ApiChecks.money(value.totalAmount(), "totalAmount");
        return Map.of("orderId", repository.insert(value));
    }
}
