package ua.duikt.workshop.model;

import java.math.BigDecimal;

public class TechnicianStats {
    private int technicianId;
    private String technicianName;
    private String specialization;
    private long ordersCount;
    private BigDecimal totalCost;
    private BigDecimal avgCost;

    public TechnicianStats() {}

    public TechnicianStats(int technicianId, String technicianName, String specialization, long ordersCount, BigDecimal totalCost, BigDecimal avgCost) {
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.specialization = specialization;
        this.ordersCount = ordersCount;
        this.totalCost = totalCost;
        this.avgCost = avgCost;
    }

    public int getTechnicianId() { return technicianId; }
    public void setTechnicianId(int technicianId) { this.technicianId = technicianId; }

    public String getTechnicianName() { return technicianName; }
    public void setTechnicianName(String technicianName) { this.technicianName = technicianName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public long getOrdersCount() { return ordersCount; }
    public void setOrdersCount(long ordersCount) { this.ordersCount = ordersCount; }

    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }

    public BigDecimal getAvgCost() { return avgCost; }
    public void setAvgCost(BigDecimal avgCost) { this.avgCost = avgCost; }
}
