package ua.duikt.workshop.model;

import java.math.BigDecimal;

public class SparePart {
    private int partId;
    private Integer orderId;
    private String partName;
    private int quantity;
    private BigDecimal unitPrice;

    public SparePart() {}

    public SparePart(int partId, Integer orderId, String partName, int quantity, BigDecimal unitPrice) {
        this.partId = partId;
        this.orderId = orderId;
        this.partName = partName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getPartId() { return partId; }
    public void setPartId(int partId) { this.partId = partId; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public String getPartName() { return partName; }
    public void setPartName(String partName) { this.partName = partName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
