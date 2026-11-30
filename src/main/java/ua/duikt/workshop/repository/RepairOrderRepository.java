package ua.duikt.workshop.repository;

import org.sql2o.Connection;
import ua.duikt.workshop.model.OrderDetailedView;
import ua.duikt.workshop.model.RepairOrder;
import ua.duikt.workshop.model.TechnicianStats;
import ua.duikt.workshop.util.Sql2oManager;

import java.util.List;

public class RepairOrderRepository {

    public List<RepairOrder> getAll() {
        String sql = "SELECT order_id, client_id, type_id, technician_id, device_model, " +
                     "issue_description, order_date, completion_date, status, estimated_cost " +
                     "FROM repair_orders ORDER BY order_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(RepairOrder.class);
        }
    }

    public RepairOrder getById(int id) {
        String sql = "SELECT order_id, client_id, type_id, technician_id, device_model, " +
                     "issue_description, order_date, completion_date, status, estimated_cost " +
                     "FROM repair_orders WHERE order_id = :id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).addParameter("id", id).executeAndFetchFirst(RepairOrder.class);
        }
    }

    public int create(RepairOrder order) {
        String sql = "INSERT INTO repair_orders (client_id, type_id, technician_id, device_model, " +
                     "issue_description, order_date, status, estimated_cost) " +
                     "VALUES (:clientId, :typeId, :technicianId, :deviceModel, :issueDescription, :orderDate, :status, :estimatedCost)";
        try (Connection con = Sql2oManager.open()) {
            Object key = con.createQuery(sql, true)
                    .bind(order)
                    .executeUpdate()
                    .getKey();
            return key != null ? ((Number) key).intValue() : 0;
        }
    }

    public boolean update(RepairOrder order) {
        String sql = "UPDATE repair_orders SET status = :status, estimated_cost = :estimatedCost, " +
                     "completion_date = :completionDate WHERE order_id = :orderId";
        try (Connection con = Sql2oManager.open()) {
            int rows = con.createQuery(sql).bind(order).executeUpdate().getResult();
            return rows > 0;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM repair_orders WHERE order_id = :id";
        try (Connection con = Sql2oManager.open()) {
            int rows = con.createQuery(sql).addParameter("id", id).executeUpdate().getResult();
            return rows > 0;
        }
    }

    public List<OrderDetailedView> getDetailedOrders() {
        String sql = "SELECT " +
                     "    ro.order_id, " +
                     "    c.first_name || ' ' || c.last_name AS client_name, " +
                     "    c.phone AS client_phone, " +
                     "    dt.type_name AS device_type, " +
                     "    ro.device_model, " +
                     "    ro.issue_description, " +
                     "    t.first_name || ' ' || t.last_name AS technician_name, " +
                     "    ro.order_date, " +
                     "    ro.completion_date, " +
                     "    ro.status, " +
                     "    ro.estimated_cost " +
                     "FROM repair_orders ro " +
                     "JOIN clients c ON ro.client_id = c.client_id " +
                     "JOIN device_types dt ON ro.type_id = dt.type_id " +
                     "JOIN technicians t ON ro.technician_id = t.technician_id " +
                     "ORDER BY ro.order_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(OrderDetailedView.class);
        }
    }

    public List<OrderDetailedView> getOrdersByStatus(String status) {
        String sql = "SELECT " +
                     "    ro.order_id, " +
                     "    c.first_name || ' ' || c.last_name AS client_name, " +
                     "    c.phone AS client_phone, " +
                     "    dt.type_name AS device_type, " +
                     "    ro.device_model, " +
                     "    ro.issue_description, " +
                     "    t.first_name || ' ' || t.last_name AS technician_name, " +
                     "    ro.order_date, " +
                     "    ro.completion_date, " +
                     "    ro.status, " +
                     "    ro.estimated_cost " +
                     "FROM repair_orders ro " +
                     "JOIN clients c ON ro.client_id = c.client_id " +
                     "JOIN device_types dt ON ro.type_id = dt.type_id " +
                     "JOIN technicians t ON ro.technician_id = t.technician_id " +
                     "WHERE ro.status = :status " +
                     "ORDER BY ro.order_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql)
                    .addParameter("status", status)
                    .executeAndFetch(OrderDetailedView.class);
        }
    }

    public List<TechnicianStats> getTechnicianStatistics() {
        String sql = "SELECT " +
                     "    t.technician_id, " +
                     "    t.first_name || ' ' || t.last_name AS technician_name, " +
                     "    t.specialization, " +
                     "    COUNT(ro.order_id) AS orders_count, " +
                     "    COALESCE(SUM(ro.estimated_cost), 0) AS total_cost, " +
                     "    COALESCE(AVG(ro.estimated_cost), 0) AS avg_cost " +
                     "FROM technicians t " +
                     "LEFT JOIN repair_orders ro ON t.technician_id = ro.technician_id " +
                     "GROUP BY t.technician_id, t.first_name, t.last_name, t.specialization " +
                     "ORDER BY orders_count DESC, total_cost DESC";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(TechnicianStats.class);
        }
    }
}
