package ua.duikt.northwind.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shippers")
public class Shipper {

    @Id
    @Column(name = "shipperid")
    private Integer shipperId;

    @Column(name = "companyname", nullable = false, length = 50)
    private String companyName;

    @Column(name = "phone", length = 30)
    private String phone;

    @OneToMany(mappedBy = "shipper", fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();

    public Shipper() {}

    public Integer getShipperId() { return shipperId; }
    public void setShipperId(Integer shipperId) { this.shipperId = shipperId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }
}
