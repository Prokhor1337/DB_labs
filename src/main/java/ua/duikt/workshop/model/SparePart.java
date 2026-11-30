package ua.duikt.workshop.model;

import java.math.BigDecimal;

public class SparePart {
    private int partId;
    private int orderId;
    private String partName;
    private int quantity;
    private BigDecimal unitPrice;

    public SparePart() {}

    public SparePart(int partId, int orderId, String partName, int quantity, BigDecimal unitPrice) {
        this.partId = partId;
        this.orderId = orderId;
        this.partName = partName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public SparePart(int orderId, String partName, int quantity, BigDecimal unitPrice) {
        this.orderId = orderId;
        this.partName = partName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getPartId() { return partId; }
    public void setPartId(int partId) { this.partId = partId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getPartName() { return partName; }
    public void setPartName(String partName) { this.partName = partName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getTotalCost() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return String.format("Деталь ID: %-3d | Замовлення #%-3d | Назва: %-35s | К-сть: %-2d | Ціна: %-8s грн | Разом: %-8s грн",
                partId, orderId, partName, quantity, unitPrice, getTotalCost());
    }
}
