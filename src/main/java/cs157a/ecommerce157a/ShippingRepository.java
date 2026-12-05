package cs157a.ecommerce157a;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import java.sql.Statement;

@Repository
public class ShippingRepository {
    private final JdbcTemplate jdbc;

    public ShippingRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Shipping> MAPPER = (rs, rowNum) ->
        new Shipping(rs.getInt("SHIPPING_ID"),
            rs.getString("ADDRESS_1"),
            rs.getString("ADDRESS_2"),
            rs.getString("CITY"),
            rs.getString("PROVINCE"),
            rs.getString("COUNTRY"),
            rs.getString("ZIP_CODE"));

    public List<Shipping> findAll() {
        // Loads every saved shipping address sorted by shipping ID.
        return jdbc.query("SELECT SHIPPING_ID, ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE FROM Shipping ORDER BY SHIPPING_ID", MAPPER);
    }

    public java.util.Optional<Shipping> findById(Integer id) {
        // Finds one shipping address by its shipping ID.
        return jdbc.query("SELECT SHIPPING_ID, ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE FROM Shipping WHERE SHIPPING_ID = ?", MAPPER, id).stream().findFirst();
    }

    public int insert(Shipping value) {
        GeneratedKeyHolder keys = new GeneratedKeyHolder();
        // Inserts a shipping address and requests the database-generated shipping ID.
        jdbc.update(connection -> {
            var statement = connection.prepareStatement(
                "INSERT INTO Shipping (ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE) VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            statement.setObject(1, value.address1());
            statement.setObject(2, value.address2());
            statement.setObject(3, value.city());
            statement.setObject(4, value.province());
            statement.setObject(5, value.country());
            statement.setObject(6, value.zipCode());
            return statement;
        }, keys);
        return java.util.Objects.requireNonNull(keys.getKey()).intValue();
    }

    public java.util.Optional<Shipping> findByCustomerId(Integer customerId) {
        // Finds the saved shipping address associated with a customer.
        return jdbc.query(
            "SELECT SHIPPING_ID, ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE FROM Shipping WHERE CUSTOMER_ID = ?",
            MAPPER,
            customerId
        ).stream().findFirst();
    }

    public void saveForCustomer(Integer customerId, Shipping value) {
        // Inserts or updates a customer's saved shipping address.
        jdbc.update(
            """
            INSERT INTO Shipping (CUSTOMER_ID, ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            ON DUPLICATE KEY UPDATE
                ADDRESS_1 = VALUES(ADDRESS_1),
                ADDRESS_2 = VALUES(ADDRESS_2),
                CITY = VALUES(CITY),
                PROVINCE = VALUES(PROVINCE),
                COUNTRY = VALUES(COUNTRY),
                ZIP_CODE = VALUES(ZIP_CODE)
            """,
            customerId,
            value.address1(),
            value.address2(),
            value.city(),
            value.province(),
            value.country(),
            value.zipCode()
        );
    }
}
