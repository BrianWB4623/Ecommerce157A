package cs157a.ecommerce157a;

import java.util.List;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InventoryRepository {

    private final JdbcTemplate jdbc;

    public InventoryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Inventory> findAll() {
        // Loads the stored inventory quantity for every product.
        return jdbc.query(
            "SELECT PRODUCT_ID, IN_STOCK_QUANTITY FROM Inventory",
            (rs, rowNum) -> new Inventory(
                rs.getInt("PRODUCT_ID"),
                rs.getInt("IN_STOCK_QUANTITY")
            )
        );
    }

    public Optional<Integer> findQuantityByProductId(Integer productId) {
        // Loads the inventory quantity for one product.
        return jdbc.query(
            "SELECT IN_STOCK_QUANTITY FROM Inventory WHERE PRODUCT_ID = ?",
            (rs, rowNum) -> rs.getInt("IN_STOCK_QUANTITY"),
            productId
        ).stream().findFirst();
    }

    public List<InventoryItem> findAllForAdmin() {
        return findAllForAdmin("", "none");
    }

    public List<InventoryItem> findAllForAdmin(String search, String sort) {
        // Builds the admin inventory query, optionally filtering by product name and sorting by quantity.
        StringBuilder sql = new StringBuilder("""
            SELECT p.PRODUCT_ID, p.NAME, p.IMAGE,
                   COALESCE(i.IN_STOCK_QUANTITY, 0) AS IN_STOCK_QUANTITY
            FROM Products p
            LEFT JOIN Inventory i ON i.PRODUCT_ID = p.PRODUCT_ID
            """);
        List<Object> parameters = new ArrayList<>();

        if (search != null && !search.isBlank()) {
            sql.append("WHERE LOWER(p.NAME) LIKE LOWER(?) ");
            parameters.add("%" + search.trim() + "%");
        }

        if ("asc".equals(sort)) {
            sql.append("ORDER BY COALESCE(i.IN_STOCK_QUANTITY, 0) ASC");
        } else if ("desc".equals(sort)) {
            sql.append("ORDER BY COALESCE(i.IN_STOCK_QUANTITY, 0) DESC");
        }

        return jdbc.query(
            sql.toString(),
            (rs, rowNum) -> {
                byte[] image = rs.getBytes("IMAGE");
                String imageDataUrl = image == null
                    ? null
                    : "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(image);

                return new InventoryItem(
                    rs.getInt("PRODUCT_ID"),
                    rs.getString("NAME"),
                    rs.getInt("IN_STOCK_QUANTITY"),
                    imageDataUrl
                );
            },
            parameters.toArray()
        );
    }

    public List<InventoryItem> findLowStockForAdmin() {
        return findAllForAdmin().stream()
            .filter(item -> item.inStockQuantity() <= 10)
            .toList();
    }

    public void insert(Inventory inventory) {
        // Inserts the initial inventory quantity for a product.
        jdbc.update(
            """
            INSERT INTO Inventory (PRODUCT_ID, IN_STOCK_QUANTITY)
            VALUES (?, ?)
            """,
            inventory.productId(),
            inventory.quantity()
        );
    }

    public int updateQuantity(Integer productId, Integer quantity) {
        // Replaces the inventory quantity for an existing product row.
        return jdbc.update(
            """
            UPDATE Inventory
            SET IN_STOCK_QUANTITY = ?
            WHERE PRODUCT_ID = ?
            """,
            quantity,
            productId
        );
    }

    public void saveQuantity(Integer productId, Integer quantity) {
        // Inserts or overwrites a product's inventory quantity in one operation.
        jdbc.update(
            """
            INSERT INTO Inventory (PRODUCT_ID, IN_STOCK_QUANTITY)
            VALUES (?, ?)
            ON DUPLICATE KEY UPDATE IN_STOCK_QUANTITY = VALUES(IN_STOCK_QUANTITY)
            """,
            productId,
            quantity
        );
    }
}
