package ua.duikt.workshop.model;

import java.math.BigDecimal;
import java.util.Date;

public class OrderDetailedView {
    private int orderId;
    private String clientName;
    private String clientPhone;
    private String deviceType;
    private String deviceModel;
    private String issueDescription;
    private String technicianName;
    private Date orderDate;
    private Date completionDate;
    private String status;
    private BigDecimal estimatedCost;

    public OrderDetailedView() {}

    public OrderDetailedView(int orderId, String clientName, String clientPhone, String deviceType, String deviceModel, String issueDescription, String technicianName, Date orderDate, Date completionDate, String status, BigDecimal estimatedCost) {
        this.orderId = orderId;
        this.clientName = clientName;
        this.clientPhone = clientPhone;
        this.deviceType = deviceType;
        this.deviceModel = deviceModel;
        this.issueDescription = issueDescription;
        this.technicianName = technicianName;
        this.orderDate = orderDate;
        this.completionDate = completionDate;
        this.status = status;
        this.estimatedCost = estimatedCost;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public String getClientPhone() { return clientPhone; }
    public void setClientPhone(String clientPhone) { this.clientPhone = clientPhone; }

    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }

    public String getDeviceModel() { return deviceModel; }
    public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }

    public String getIssueDescription() { return issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }

    public String getTechnicianName() { return technicianName; }
    public void setTechnicianName(String technicianName) { this.technicianName = technicianName; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public Date getCompletionDate() { return completionDate; }
    public void setCompletionDate(Date completionDate) { this.completionDate = completionDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }
}
