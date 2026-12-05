package cs157a.ecommerce157a;

import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository 
public class CustomerRepository {
    private final JdbcTemplate jdbc;

    public CustomerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(String firstName, String lastName, String phone, String email, String password) {
        // Inserts a newly registered customer's account details.
        String sql = """
            INSERT INTO Customers
                (FIRST_NAME, LAST_NAME, PHONE, EMAIL, PASSWORD)
            VALUES (?, ?, ?, ?, ?)
            """;

        jdbc.update(sql, firstName, lastName, phone, email, password);
    }

    public boolean emailExists(String email) { 
        // Counts customers using the supplied email address to detect duplicates.
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM Customers WHERE EMAIL = ?",
            Integer.class,
            email);

            return count != null && count > 0;
    }

    public boolean credentialsMatch(String email, String password) {
        // Counts customers whose email and password match the login request.
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM Customers WHERE EMAIL = ? AND PASSWORD = ?",
            Integer.class,
            email,
            password);

        return count != null && count > 0;
    }

    public Optional<Integer> findCustomerId(String email, String password) {
        // Finds the customer ID associated with valid login credentials.
        return jdbc.query(
            "SELECT CUSTOMER_ID FROM Customers WHERE EMAIL = ? AND PASSWORD = ?",
            (rs, rowNum) -> rs.getInt("CUSTOMER_ID"),
            email,
            password
        ).stream().findFirst();
    }

    public Optional<Customer> findById(Integer customerId) {
        // Loads all stored account fields for one customer ID.
        return jdbc.query(
            "SELECT CUSTOMER_ID, FIRST_NAME, LAST_NAME, PHONE, PASSWORD, EMAIL FROM Customers WHERE CUSTOMER_ID = ?",
            (rs, rowNum) -> new Customer(
                rs.getInt("CUSTOMER_ID"),
                rs.getString("FIRST_NAME"),
                rs.getString("LAST_NAME"),
                rs.getString("PHONE"),
                rs.getString("PASSWORD"),
                rs.getString("EMAIL")
            ),
            customerId
        ).stream().findFirst();
    }

    public void updateProfile(Integer customerId, String firstName, String lastName,
            String phone, String email) {
        // Updates the editable profile fields for one customer.
        jdbc.update(
            "UPDATE Customers SET FIRST_NAME = ?, LAST_NAME = ?, PHONE = ?, EMAIL = ? WHERE CUSTOMER_ID = ?",
            firstName,
            lastName,
            phone,
            email,
            customerId
        );
    }
}
