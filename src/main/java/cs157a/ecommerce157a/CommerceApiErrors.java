package cs157a.ecommerce157a;

import java.sql.SQLException;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = {
    OrderController.class,
    OrderDetailsController.class,
    ReviewsController.class,
    ShippingController.class,
    EmployeeController.class
})

public class CommerceApiErrors {
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, String>> databaseError(DataAccessException error) {
        for (Throwable cause = error; cause != null; cause = cause.getCause()) {
            if (cause instanceof SQLException sql) {
                for (SQLException next = sql; next != null; next = next.getNextException()) {
                    if ("45000".equals(next.getSQLState())
                            && "Insufficient stock or missing inventory".equals(next.getMessage())) {
                        return response(HttpStatus.CONFLICT, "Insufficient stock or missing inventory");
                    }
                }
            }
        }
        if (error instanceof DuplicateKeyException) {
            return response(HttpStatus.CONFLICT, "A record with these IDs already exists");
        }
        if (error instanceof DataIntegrityViolationException) {
            return response(HttpStatus.BAD_REQUEST,
                "A database constraint failed; check referenced IDs and field values");
        }
        return response(HttpStatus.INTERNAL_SERVER_ERROR, "The database operation failed");
    }

    private ResponseEntity<Map<String, String>> response(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("message", message));
    }
}
