package cs157a.ecommerce157a;

import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

final class ApiChecks {
    private ApiChecks() {}

    static void require(boolean valid, String message) {
        if (!valid) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    static void id(Integer value, String name) {
        require(value != null && value > 0, name + " must be a positive integer");
    }

    static void text(String value, String name, int max, boolean required) {
        require(!required || (value != null && !value.isBlank()), name + " is required");
        require(value == null || value.length() <= max, name + " is too long");
    }

    static void money(BigDecimal value, String name) {
        BigDecimal normalized;
        require(value != null, name + " is required");
        require(value.signum() >= 0, name + " cannot be negative");
        
        normalized = value.stripTrailingZeros();
        
        require(normalized.scale() <= 2 && normalized.precision() - normalized.scale() <= 62,
            name + " must fit DECIMAL(64,2)");
    }
}
