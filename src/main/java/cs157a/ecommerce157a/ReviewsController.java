package cs157a.ecommerce157a;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewsController {
    private final ReviewsRepository repository;

    public ReviewsController(ReviewsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Reviews> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{customerId}/{productId}")
    public ResponseEntity<Reviews> findById(
        @PathVariable("customerId") Integer customerId,
        @PathVariable("productId") Integer productId) {
        return ResponseEntity.of(repository.findById(customerId, productId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody Reviews value) {
        ApiChecks.id(value.customerId(), "customerId");
        ApiChecks.id(value.productId(), "productId");
        ApiChecks.require(value.starRating() != null && value.starRating() >= 0
            && value.starRating() <= 5, "starRating must be between 0 and 5");
        repository.insert(value);
    }
}
