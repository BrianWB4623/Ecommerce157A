package cs157a.ecommerce157a;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order-details")
public class OrderDetailsController {
    private final OrderDetailsRepository repository;

    public OrderDetailsController(OrderDetailsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<OrderDetails> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{orderId}/{productId}")
    public ResponseEntity<OrderDetails> findById(
        @PathVariable("orderId") Integer orderId,
        @PathVariable("productId") Integer productId) {
        return ResponseEntity.of(repository.findById(orderId, productId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody OrderDetails value) {
        ApiChecks.id(value.orderId(), "orderId");
        ApiChecks.id(value.productId(), "productId");
        ApiChecks.require(value.quantity() != null && value.quantity() > 0,
            "quantity must be greater than zero");
        ApiChecks.money(value.purchasePrice(), "purchasePrice");
        repository.insert(value);
    }
}
