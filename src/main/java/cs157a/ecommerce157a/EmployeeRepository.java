package cs157a.ecommerce157a;

import java.math.BigDecimal;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbc;

    public EmployeeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Passwords are excluded from query results.
    public record EmployeeSummary(
        Integer employeeId,
        String firstName,
        String lastName,
        String email,
        BigDecimal salary
    ) {}

    private static final RowMapper<EmployeeSummary> MAPPER =
        (rs, rowNum) -> new EmployeeSummary(
            rs.getInt("EMPLOYEE_ID"),
            rs.getString("FIRST_NAME"),
            rs.getString("LAST_NAME"),
            rs.getString("EMAIL"),
            rs.getBigDecimal("SALARY")
        );

    public List<EmployeeSummary> findAll() {
        // Loads all employees without exposing their passwords.
        return jdbc.query(
            """
            SELECT EMPLOYEE_ID, FIRST_NAME, LAST_NAME, EMAIL, SALARY
            FROM Employee
            ORDER BY EMPLOYEE_ID
            """,
            MAPPER
        );
    }

    public Optional<EmployeeSummary> findById(Integer employeeId) {
        // Loads one employee summary by employee ID without exposing its password.
        return jdbc.query(
            """
            SELECT EMPLOYEE_ID, FIRST_NAME, LAST_NAME, EMAIL, SALARY
            FROM Employee
            WHERE EMPLOYEE_ID = ?
            """,
            MAPPER,
            employeeId
        ).stream().findFirst();
    }

    public Optional<Integer> findEmployeeId(String email, String password) {
        // Finds an employee ID when the supplied credentials are valid.
        return jdbc.query(
            "SELECT EMPLOYEE_ID FROM Employee WHERE EMAIL = ? AND PASSWORD = ?",
            (rs, rowNum) -> rs.getInt("EMPLOYEE_ID"),
            email,
            password
        ).stream().findFirst();
    }

    public int insert(Employee employee) {
        GeneratedKeyHolder keys = new GeneratedKeyHolder();

        // Inserts an employee and requests the database-generated employee ID.
        jdbc.update(connection -> {
            var statement = connection.prepareStatement(
                """
                INSERT INTO Employee
                    (FIRST_NAME, LAST_NAME, PASSWORD, EMAIL, SALARY)
                VALUES (?, ?, ?, ?, ?)
                """,
                Statement.RETURN_GENERATED_KEYS
            );

        statement.setString(1, employee.firstName());
        statement.setString(2, employee.lastName());
        statement.setString(3, employee.password());
        statement.setString(4, employee.email());
        statement.setBigDecimal(5, employee.salary());

        return statement;
    }, keys);

    return Objects.requireNonNull(keys.getKey()).intValue();
    }

    public int deleteById(Integer employeeId) {
        // Deletes the employee identified by the supplied employee ID.
        return jdbc.update(
            "DELETE FROM Employee WHERE EMPLOYEE_ID = ?",
            employeeId
    );
}
}
