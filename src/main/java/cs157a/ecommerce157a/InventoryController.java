package cs157a.ecommerce157a;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(InventoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/inventory")
    @ResponseBody
    public List<Inventory> getInventory() {
        return repository.findAll();
    }

    @PostMapping("/inventory")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public void createInventory(@RequestBody Inventory inventory) {
        ApiChecks.id(inventory.productId(), "productId");

        if (inventory.productId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Missing Product ID"
            );
        }

        validateQuantity(inventory.quantity());

        try {
            repository.insert(inventory);
        } catch (DuplicateKeyException exception) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Inventory already exists for this product",
                exception
            );
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Inventory violates a database constraint; check the product ID",
                exception
            );
        }
    }

    public record QuantityRequest(Integer quantity) {}

    @PutMapping("/inventory/{productId}")
    @ResponseBody
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateQuantity(
        @PathVariable("productId") Integer productId,
        @RequestBody QuantityRequest request) {

        ApiChecks.id(productId, "productId");
        validateQuantity(request.quantity());

        int updated = repository.updateQuantity(
            productId,
            request.quantity()
        );

        if (updated == 0) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Inventory not found"
            );
        }
    }

    private void validateQuantity(Integer quantity) {
        ApiChecks.require(
            quantity != null && quantity >= 0,
    "Quantity must be zero or greater"
        );
    }

    @PostMapping("/admin/inventory/add")
    public String addInventory(
        @RequestParam Integer productId,
        @RequestParam Integer quantity
    ) {
        repository.saveQuantity(productId, quantity);
        return "redirect:/admin/inventory";
    }

    @PostMapping("/admin/inventory/update")
    public String updateInventoryPage(
        @RequestParam Integer productId,
        @RequestParam Integer inStockQuantity
    ) {
        repository.saveQuantity(productId, inStockQuantity);
        return "redirect:/admin/inventory";
    }
}
