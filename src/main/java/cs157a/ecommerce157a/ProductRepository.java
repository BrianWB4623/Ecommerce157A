package cs157a.ecommerce157a;

import java.util.List;
import java.util.Optional;
import java.sql.Types;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbc;

    public ProductRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Product> findAll() {
        String sql = """
            SELECT PRODUCT_ID, NAME, MANF, CATEGORY,
                   DESCRIPTION, IMAGE, PRICE
            FROM Products
            """;

        return jdbc.query(sql, (rs, rowNum) -> new Product(
            rs.getInt("PRODUCT_ID"),
            rs.getString("NAME"),
            rs.getString("MANF"),
            rs.getString("CATEGORY"),
            rs.getString("DESCRIPTION"),
            rs.getBytes("IMAGE"),
            rs.getBigDecimal("PRICE")
        ));
    }

    public int countProducts() {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM Products",
            Integer.class
        );
        return count == null ? 0 : count;
    }

    public Optional<Product> findById(Integer id) {
        List<Product> products = jdbc.query(
            """
            SELECT PRODUCT_ID, NAME, MANF, CATEGORY,
                   DESCRIPTION, IMAGE, PRICE
            FROM Products
            WHERE PRODUCT_ID = ?
            """,
            (rs, rowNum) -> new Product(
                rs.getInt("PRODUCT_ID"),
                rs.getString("NAME"),
                rs.getString("MANF"),
                rs.getString("CATEGORY"),
                rs.getString("DESCRIPTION"),
                rs.getBytes("IMAGE"),
                rs.getBigDecimal("PRICE")
            ),
            id
        );

        return products.stream().findFirst();
    }

    public void insert(Product product) {
        String sql = """
            INSERT INTO Products
                (NAME, MANF, CATEGORY, DESCRIPTION, IMAGE, PRICE)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        jdbc.update(connection -> {
            var statement = connection.prepareStatement(sql);
            statement.setString(1, product.name());
            statement.setString(2, product.manf());
            statement.setString(3, product.category());
            statement.setString(4, product.description());

            if (product.image() == null) {
                statement.setNull(5, Types.BLOB);
            } else {
                statement.setBytes(5, product.image());
            }

            statement.setBigDecimal(6, product.price());
            return statement;
        });
    }

    public int deleteById(Integer id) {
    return jdbc.update(
        "DELETE FROM Products WHERE PRODUCT_ID = ?",
        id
    );
    }   

    public void update(Product product) {
        String sql = """
            UPDATE Products
            SET NAME = ?, MANF = ?, CATEGORY = ?, DESCRIPTION = ?, IMAGE = ?, PRICE = ?
            WHERE PRODUCT_ID = ?
            """;

        jdbc.update(connection -> {
            var statement = connection.prepareStatement(sql);
            statement.setString(1, product.name());
            statement.setString(2, product.manf());
            statement.setString(3, product.category());
            statement.setString(4, product.description());

            if (product.image() == null) {
                statement.setNull(5, Types.BLOB);
            } else {
                statement.setBytes(5, product.image());
            }

            statement.setBigDecimal(6, product.price());
            statement.setInt(7, product.productId());
            return statement;
        });
    }
}
