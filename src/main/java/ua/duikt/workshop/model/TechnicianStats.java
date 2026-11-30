package ua.duikt.workshop.model;

import java.math.BigDecimal;

public class TechnicianStats {
    private int technicianId;
    private String technicianFullName;
    private String specialization;
    private int totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal averageOrderCost;

    public TechnicianStats(int technicianId, String technicianFullName, String specialization,
                           int totalOrders, BigDecimal totalRevenue, BigDecimal averageOrderCost) {
        this.technicianId = technicianId;
        this.technicianFullName = technicianFullName;
        this.specialization = specialization;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.averageOrderCost = averageOrderCost;
    }

    public int getTechnicianId() { return technicianId; }
    public String getTechnicianFullName() { return technicianFullName; }
    public String getSpecialization() { return specialization; }
    public int getTotalOrders() { return totalOrders; }
    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public BigDecimal getAverageOrderCost() { return averageOrderCost; }

    @Override
    public String toString() {
        return String.format(
                "| ID: %-2d | %-20s | %-30s | Замовлень: %-2d | Сума: %-9s грн | Сер. чек: %-8s грн |",
                technicianId, technicianFullName, specialization, totalOrders, totalRevenue, averageOrderCost
        );
    }
}
