package cs157a.ecommerce157a;

import java.math.BigDecimal;

public record AdminOrderDetail(
    Integer orderId,
    Integer productId,
    String productName,
    Integer quantity,
    BigDecimal purchasePrice
) {
    public BigDecimal subtotal() {
        return purchasePrice.multiply(BigDecimal.valueOf(quantity));
    }
}
