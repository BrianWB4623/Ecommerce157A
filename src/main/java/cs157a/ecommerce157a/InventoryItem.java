package cs157a.ecommerce157a;

public record InventoryItem(
    Integer productId,
    String productName,
    Integer inStockQuantity,
    String imageDataUrl
) {}
