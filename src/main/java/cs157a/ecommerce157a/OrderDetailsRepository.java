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
        return jdbc.query("SELECT ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE FROM OrderDetails ORDER BY ORDER_ID, PRODUCT_ID", MAPPER);
    }

    public java.util.Optional<OrderDetails> findById(Integer orderId, Integer productId) {
        return jdbc.query("SELECT ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE FROM OrderDetails WHERE ORDER_ID = ? AND PRODUCT_ID = ?", MAPPER, orderId, productId).stream().findFirst();
    }

    public void insert(OrderDetails value) {
        jdbc.update("INSERT INTO OrderDetails (ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE) VALUES (?, ?, ?, ?)",
            value.orderId(), value.productId(), value.quantity(), value.purchasePrice());
    }
}
