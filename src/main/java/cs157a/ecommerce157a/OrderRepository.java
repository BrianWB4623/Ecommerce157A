package cs157a.ecommerce157a;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import java.sql.Statement;

@Repository
public class OrderRepository {
    private final JdbcTemplate jdbc;

    public OrderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public record StoredOrder(Integer orderId, Integer customerId,
            Integer shippingId, java.time.LocalDateTime orderDate,
            java.math.BigDecimal totalAmount, Status orderStatus) {}

    private static final RowMapper<StoredOrder> MAPPER = (rs, rowNum) ->
        new StoredOrder(rs.getInt("ORDER_ID"),
            rs.getInt("CUSTOMER_ID"),
            rs.getInt("SHIPPING_ID"),
            rs.getTimestamp("ORDER_DATE").toLocalDateTime(),
            rs.getBigDecimal("TOTAL_AMOUNT"),
            statusFromDatabase(rs.getInt("ORDER_STATUS")));

    public List<StoredOrder> findAll() {
        // Loads every order sorted by its order ID.
        return jdbc.query("SELECT ORDER_ID, CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS FROM Orders ORDER BY ORDER_ID", MAPPER);
    }

    public List<StoredOrder> findByCustomerId(Integer customerId) {
        // Loads a customer's orders with the newest orders first.
        return jdbc.query(
            "SELECT ORDER_ID, CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS "
                + "FROM Orders WHERE CUSTOMER_ID = ? ORDER BY ORDER_DATE DESC, ORDER_ID DESC",
            MAPPER,
            customerId
        );
    }

    public int countByStatus(Status status) {
        // Counts orders currently having the requested status.
        return jdbc.queryForObject(
            "SELECT COUNT(*) FROM Orders WHERE ORDER_STATUS = ?",
            Integer.class,
            statusToDatabase(status)
        );
    }

    public BigDecimal totalRevenue() {
        // Calculates the total amount across all orders.
        return jdbc.queryForObject(
            "SELECT COALESCE(SUM(TOTAL_AMOUNT), 0) FROM Orders",
            BigDecimal.class
        );
    }

    public List<StoredOrder> findPlacedSince(LocalDateTime since) {
        // Loads orders placed on or after the supplied timestamp.
        return jdbc.query(
            "SELECT ORDER_ID, CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS "
                + "FROM Orders WHERE ORDER_DATE >= ? ORDER BY ORDER_DATE DESC, ORDER_ID DESC",
            MAPPER,
            java.sql.Timestamp.valueOf(since)
        );
    }

    public java.util.Optional<StoredOrder> findById(Integer orderId) {
        // Finds one order by its order ID.
        return jdbc.query("SELECT ORDER_ID, CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS FROM Orders WHERE ORDER_ID = ?", MAPPER, orderId).stream().findFirst();
    }

    public int updateStatus(Integer orderId, Status status) {
        // Changes the status of one order.
        return jdbc.update(
            "UPDATE Orders SET ORDER_STATUS = ? WHERE ORDER_ID = ?",
            statusToDatabase(status),
            orderId
        );
    }

    public int insert(Order value) {
        GeneratedKeyHolder keys = new GeneratedKeyHolder();
        // Inserts an order and requests the database-generated order ID.
        jdbc.update(connection -> {
            var statement = connection.prepareStatement(
                "INSERT INTO Orders (CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS) VALUES (?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            statement.setObject(1, value.customerId());
            statement.setObject(2, value.shippingId());
            statement.setObject(3, java.sql.Timestamp.valueOf(value.orderDate()));
            statement.setObject(4, value.totalAmount());
            statement.setObject(5, statusToDatabase(value.orderStatus()));
            return statement;
        }, keys);
        return java.util.Objects.requireNonNull(keys.getKey()).intValue();
    }

    // Explicit codes preserve database meaning if enum declaration order changes.
    static int statusToDatabase(Status status) {
        return switch (status) {
            case PENDING -> 0;
            case SHIPPED -> 1;
            case COMPLETED -> 2;
        };
    }

    static Status statusFromDatabase(int code) throws java.sql.SQLException {
        return switch (code) {
            case 0 -> Status.PENDING;
            case 1 -> Status.SHIPPED;
            case 2 -> Status.COMPLETED;
            default -> throw new java.sql.SQLException("Unknown ORDER_STATUS: " + code);
        };
    }
}
