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
        return jdbc.query("SELECT CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW FROM Reviews ORDER BY CUSTOMER_ID, PRODUCT_ID", MAPPER);
    }

    public java.util.Optional<Reviews> findById(Integer customerId, Integer productId) {
        return jdbc.query("SELECT CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW FROM Reviews WHERE CUSTOMER_ID = ? AND PRODUCT_ID = ?", MAPPER, customerId, productId).stream().findFirst();
    }

    public void insert(Reviews value) {
        jdbc.update("INSERT INTO Reviews (CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW) VALUES (?, ?, ?, ?)",
            value.customerId(), value.productId(), value.starRating(), value.review());
    }
}
