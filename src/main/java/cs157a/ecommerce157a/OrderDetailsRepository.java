package cs157a.ecommerce157a;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDetailsRepository {
    private final JdbcTemplate jdbc;

    public OrderDetailsRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<OrderDetails> MAPPER = (rs, rowNum) ->
        new OrderDetails(rs.getInt("ORDER_ID"),
            rs.getInt("PRODUCT_ID"),
            rs.getInt("QUANTITY"),
            rs.getBigDecimal("PURCHASE_PRICE"));

    public List<OrderDetails> findAll() {
        // Loads every order line sorted by order and product.
        return jdbc.query("SELECT ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE FROM OrderDetails ORDER BY ORDER_ID, PRODUCT_ID", MAPPER);
    }

    public List<AdminOrderDetail> findByOrderId(Integer orderId) {
        // Loads an order's line items together with their product names for administration.
        return jdbc.query(
            "SELECT od.ORDER_ID, od.PRODUCT_ID, p.NAME AS PRODUCT_NAME, "
                + "od.QUANTITY, od.PURCHASE_PRICE "
                + "FROM OrderDetails od "
                + "JOIN Products p ON p.PRODUCT_ID = od.PRODUCT_ID "
                + "WHERE od.ORDER_ID = ? ORDER BY od.PRODUCT_ID",
            (rs, rowNum) -> new AdminOrderDetail(
                rs.getInt("ORDER_ID"),
                rs.getInt("PRODUCT_ID"),
                rs.getString("PRODUCT_NAME"),
                rs.getInt("QUANTITY"),
                rs.getBigDecimal("PURCHASE_PRICE")),
            orderId);
    }

    public java.util.Optional<OrderDetails> findById(Integer orderId, Integer productId) {
        // Finds one order line by its order and product identifiers.
        return jdbc.query("SELECT ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE FROM OrderDetails WHERE ORDER_ID = ? AND PRODUCT_ID = ?", MAPPER, orderId, productId).stream().findFirst();
    }

    public void insert(OrderDetails value) {
        // Inserts one product line into an order.
        jdbc.update("INSERT INTO OrderDetails (ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE) VALUES (?, ?, ?, ?)",
            value.orderId(), value.productId(), value.quantity(), value.purchasePrice());
    }
}
