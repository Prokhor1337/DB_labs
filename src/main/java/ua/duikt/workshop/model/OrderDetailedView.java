package ua.duikt.workshop.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderDetailedView {
    private int orderId;
    private String clientFullName;
    private String clientPhone;
    private String deviceTypeName;
    private String deviceModel;
    private String issueDescription;
    private String technicianFullName;
    private LocalDateTime orderDate;
    private LocalDateTime completionDate;
    private String status;
    private BigDecimal estimatedCost;

    public OrderDetailedView(int orderId, String clientFullName, String clientPhone, String deviceTypeName,
                             String deviceModel, String issueDescription, String technicianFullName,
                             LocalDateTime orderDate, LocalDateTime completionDate, String status, BigDecimal estimatedCost) {
        this.orderId = orderId;
        this.clientFullName = clientFullName;
        this.clientPhone = clientPhone;
        this.deviceTypeName = deviceTypeName;
        this.deviceModel = deviceModel;
        this.issueDescription = issueDescription;
        this.technicianFullName = technicianFullName;
        this.orderDate = orderDate;
        this.completionDate = completionDate;
        this.status = status;
        this.estimatedCost = estimatedCost;
    }

    public int getOrderId() { return orderId; }
    public String getClientFullName() { return clientFullName; }
    public String getClientPhone() { return clientPhone; }
    public String getDeviceTypeName() { return deviceTypeName; }
    public String getDeviceModel() { return deviceModel; }
    public String getIssueDescription() { return issueDescription; }
    public String getTechnicianFullName() { return technicianFullName; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public LocalDateTime getCompletionDate() { return completionDate; }
    public String getStatus() { return status; }
    public BigDecimal getEstimatedCost() { return estimatedCost; }

    @Override
    public String toString() {
        return String.format(
                "| #%-3d | %-20s | %-15s | %-10s | %-18s | %-20s | %-14s | %-8s грн |",
                orderId, clientFullName, clientPhone, deviceTypeName, deviceModel, technicianFullName, status, estimatedCost
        );
    }
}
