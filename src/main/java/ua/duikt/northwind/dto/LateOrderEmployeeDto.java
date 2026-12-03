package ua.duikt.northwind.dto;

public class LateOrderEmployeeDto {
    private final Integer orderId;
    private final String firstName;
    private final String lastName;

    public LateOrderEmployeeDto(Integer orderId, String firstName, String lastName) {
        this.orderId = orderId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Integer getOrderId() { return orderId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
