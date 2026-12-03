package cs157a.ecommerce157a;

import java.math.BigDecimal;

public record CartItem(
    Product product,
    Integer quantity,
    BigDecimal subtotal
) {}
