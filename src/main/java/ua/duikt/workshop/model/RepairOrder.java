package ua.duikt.workshop.model;

import java.math.BigDecimal;
import java.util.Date;

public class RepairOrder {
    private int orderId;
    private int clientId;
    private int typeId;
    private int technicianId;
    private String deviceModel;
    private String issueDescription;
    private Date orderDate;
    private Date completionDate;
    private String status;
    private BigDecimal estimatedCost;

    public RepairOrder() {}

    public RepairOrder(int clientId, int typeId, int technicianId, String deviceModel, String issueDescription, Date orderDate, String status, BigDecimal estimatedCost) {
        this.clientId = clientId;
        this.typeId = typeId;
        this.technicianId = technicianId;
        this.deviceModel = deviceModel;
        this.issueDescription = issueDescription;
        this.orderDate = orderDate;
        this.status = status;
        this.estimatedCost = estimatedCost;
    }

    public RepairOrder(int orderId, int clientId, int typeId, int technicianId, String deviceModel, String issueDescription, Date orderDate, Date completionDate, String status, BigDecimal estimatedCost) {
        this.orderId = orderId;
        this.clientId = clientId;
        this.typeId = typeId;
        this.technicianId = technicianId;
        this.deviceModel = deviceModel;
        this.issueDescription = issueDescription;
        this.orderDate = orderDate;
        this.completionDate = completionDate;
        this.status = status;
        this.estimatedCost = estimatedCost;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }

    public int getTechnicianId() { return technicianId; }
    public void setTechnicianId(int technicianId) { this.technicianId = technicianId; }

    public String getDeviceModel() { return deviceModel; }
    public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }

    public String getIssueDescription() { return issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public Date getCompletionDate() { return completionDate; }
    public void setCompletionDate(Date completionDate) { this.completionDate = completionDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }
}
