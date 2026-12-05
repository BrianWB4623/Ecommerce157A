package cs157a.ecommerce157a;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CartRepository {

    private final JdbcTemplate jdbc;

    public CartRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CartItem> findByCustomerId(Integer customerId) {
        // Loads a customer's cart items with product details and calculated subtotals.
        return jdbc.query(
            """
            SELECT p.PRODUCT_ID, p.NAME, p.MANF, p.CATEGORY,
                   p.DESCRIPTION, p.IMAGE, p.PRICE,
                   c.QUANTITY, (p.PRICE * c.QUANTITY) AS SUBTOTAL
            FROM CartItems c
            JOIN Products p ON p.PRODUCT_ID = c.PRODUCT_ID
            WHERE c.CUSTOMER_ID = ?
            ORDER BY p.NAME
            """,
            (rs, rowNum) -> new CartItem(
                new Product(
                    rs.getInt("PRODUCT_ID"),
                    rs.getString("NAME"),
                    rs.getString("MANF"),
                    rs.getString("CATEGORY"),
                    rs.getString("DESCRIPTION"),
                    rs.getBytes("IMAGE"),
                    rs.getBigDecimal("PRICE")
                ),
                rs.getInt("QUANTITY"),
                rs.getBigDecimal("SUBTOTAL")
            ),
            customerId
        );
    }

    public void add(Integer customerId, Integer productId, Integer quantity) {
        // Adds a product to the cart or increases its quantity when it is already present.
        jdbc.update(
            """
            INSERT INTO CartItems (CUSTOMER_ID, PRODUCT_ID, QUANTITY)
            VALUES (?, ?, ?)
            ON DUPLICATE KEY UPDATE QUANTITY = QUANTITY + VALUES(QUANTITY)
            """,
            customerId,
            productId,
            quantity
        );
    }

    public void update(Integer customerId, Integer productId, Integer quantity) {
        // Replaces the quantity for one product in a customer's cart.
        jdbc.update(
            "UPDATE CartItems SET QUANTITY = ? WHERE CUSTOMER_ID = ? AND PRODUCT_ID = ?",
            quantity,
            customerId,
            productId
        );
    }

    public void remove(Integer customerId, Integer productId) {
        // Removes one product from a customer's cart.
        jdbc.update(
            "DELETE FROM CartItems WHERE CUSTOMER_ID = ? AND PRODUCT_ID = ?",
            customerId,
            productId
        );
    }

    public void clear(Integer customerId) {
        // Removes every cart item belonging to a customer.
        jdbc.update("DELETE FROM CartItems WHERE CUSTOMER_ID = ?", customerId);
    }
}
