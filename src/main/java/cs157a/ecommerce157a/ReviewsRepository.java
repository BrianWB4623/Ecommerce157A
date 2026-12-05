package cs157a.ecommerce157a;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ReviewsRepository {
    private final JdbcTemplate jdbc;

    public ReviewsRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Reviews> MAPPER = (rs, rowNum) ->
        new Reviews(rs.getInt("CUSTOMER_ID"),
            rs.getInt("PRODUCT_ID"),
            rs.getInt("STAR_RATING"),
            rs.getString("REVIEW"));

    public List<Reviews> findAll() {
        // Loads every review sorted by customer and product.
        return jdbc.query("SELECT CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW FROM Reviews ORDER BY CUSTOMER_ID, PRODUCT_ID", MAPPER);
    }

    public java.util.Optional<Reviews> findById(Integer customerId, Integer productId) {
        // Finds one review by its customer and product identifiers.
        return jdbc.query("SELECT CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW FROM Reviews WHERE CUSTOMER_ID = ? AND PRODUCT_ID = ?", MAPPER, customerId, productId).stream().findFirst();
    }

    public List<CustomerReview> findByProductId(Integer productId) {
        // Loads a product's reviews with the reviewing customers' first names.
        return jdbc.query(
            "SELECT c.FIRST_NAME, r.STAR_RATING, r.REVIEW "
                + "FROM Reviews r "
                + "JOIN Customers c ON c.CUSTOMER_ID = r.CUSTOMER_ID "
                + "WHERE r.PRODUCT_ID = ? "
                + "ORDER BY r.CUSTOMER_ID",
            (rs, rowNum) -> new CustomerReview(
                rs.getString("FIRST_NAME"),
                rs.getInt("STAR_RATING"),
                rs.getString("REVIEW")),
            productId);
    }

    public void insert(Reviews value) {
        // Inserts a new review for a customer and product pair.
        jdbc.update("INSERT INTO Reviews (CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW) VALUES (?, ?, ?, ?)",
            value.customerId(), value.productId(), value.starRating(), value.review());
    }

    public void save(Reviews value) {
        // Inserts a review or updates the existing review for the same customer and product.
        jdbc.update(
            "INSERT INTO Reviews (CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW) VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE STAR_RATING = VALUES(STAR_RATING), REVIEW = VALUES(REVIEW)",
            value.customerId(),
            value.productId(),
            value.starRating(),
            value.review());
    }
}
