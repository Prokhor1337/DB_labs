package ua.duikt.northwind.dto;

public class ProductOrderTotalDto {
    private final Integer productId;
    private final String productName;
    private final Long totalQuantity;

    public ProductOrderTotalDto(Integer productId, String productName, Long totalQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.totalQuantity = totalQuantity;
    }

    public Integer getProductId() { return productId; }
    public String getProductName() { return productName; }
    public Long getTotalQuantity() { return totalQuantity; }
}
