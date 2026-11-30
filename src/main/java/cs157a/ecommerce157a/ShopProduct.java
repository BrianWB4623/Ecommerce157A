package cs157a.ecommerce157a;

import java.math.BigDecimal;

public record ShopProduct(
    Integer productId,
    String name,
    String description,
    BigDecimal price,
    String imageDataUrl
) {}
