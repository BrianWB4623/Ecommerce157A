package cs157a.ecommerce157a;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository 
public class CustomerRepository {
    private final JdbcTemplate jdbc;

    public CustomerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(String firstName, String lastName, String phone, String email, String password) {
        String sql = """
            INSERT INTO Customers
                (FIRST_NAME, LAST_NAME, PHONE, EMAIL, PASSWORD)
            VALUES (?, ?, ?, ?, ?)
            """;

        jdbc.update(sql, firstName, lastName, phone, email, password);
    }

    public boolean emailExists(String email) { 
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM Customers WHERE EMAIL = ?",
            Integer.class,
            email);

            return count != null && count > 0;
    }

    public boolean credentialsMatch(String email, String password) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM Customers WHERE EMAIL = ? AND PASSWORD = ?",
            Integer.class,
            email,
            password);

        return count != null && count > 0;
    }
}
