package ua.duikt.workshop.dao;

import ua.duikt.workshop.model.OrderDetailedView;
import ua.duikt.workshop.model.RepairOrder;
import ua.duikt.workshop.model.TechnicianStats;
import ua.duikt.workshop.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepairOrderDAO {

    public List<RepairOrder> getAll() {
        List<RepairOrder> list = new ArrayList<>();
        String sql = "SELECT order_id, client_id, type_id, technician_id, device_model, issue_description, " +
                     "order_date, completion_date, status, estimated_cost FROM repair_orders ORDER BY order_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Помилка читання замовлень: " + e.getMessage());
        }
        return list;
    }

    public Optional<RepairOrder> getById(int id) {
        String sql = "SELECT order_id, client_id, type_id, technician_id, device_model, issue_description, " +
                     "order_date, completion_date, status, estimated_cost FROM repair_orders WHERE order_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку замовлення за ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    public int insert(RepairOrder o) {
        String sql = "INSERT INTO repair_orders (client_id, type_id, technician_id, device_model, " +
                     "issue_description, order_date, status, estimated_cost) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING order_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, o.getClientId());
            ps.setInt(2, o.getTypeId());
            ps.setInt(3, o.getTechnicianId());
            ps.setString(4, o.getDeviceModel());
            ps.setString(5, o.getIssueDescription());
            ps.setTimestamp(6, Timestamp.valueOf(o.getOrderDate()));
            ps.setString(7, o.getStatus());
            ps.setBigDecimal(8, o.getEstimatedCost());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    o.setOrderId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка додавання замовлення: " + e.getMessage());
        }
        return -1;
    }

    public boolean updateStatus(int orderId, String newStatus) {
        String sql = "UPDATE repair_orders SET status = ?, completion_date = " +
                     "(CASE WHEN ? IN ('Готово', 'Видано клієнту') THEN CURRENT_TIMESTAMP ELSE completion_date END) " +
                     "WHERE order_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newStatus);
            ps.setString(2, newStatus);
            ps.setInt(3, orderId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка оновлення статусу: " + e.getMessage());
            return false;
        }
    }

    public boolean updateCost(int orderId, BigDecimal newCost) {
        String sql = "UPDATE repair_orders SET estimated_cost = ? WHERE order_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, newCost);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка оновлення вартості: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int orderId) {
        String sql = "DELETE FROM repair_orders WHERE order_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка видалення замовлення: " + e.getMessage());
            return false;
        }
    }

    public List<OrderDetailedView> getDetailedOrders() {
        List<OrderDetailedView> result = new ArrayList<>();
        String sql =
                "SELECT " +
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

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp ordTs = rs.getTimestamp("order_date");
                Timestamp compTs = rs.getTimestamp("completion_date");

                result.add(new OrderDetailedView(
                        rs.getInt("order_id"),
                        rs.getString("client_name"),
                        rs.getString("client_phone"),
                        rs.getString("device_type"),
                        rs.getString("device_model"),
                        rs.getString("issue_description"),
                        rs.getString("technician_name"),
                        ordTs != null ? ordTs.toLocalDateTime() : null,
                        compTs != null ? compTs.toLocalDateTime() : null,
                        rs.getString("status"),
                        rs.getBigDecimal("estimated_cost")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка виконання JOIN запиту: " + e.getMessage());
        }
        return result;
    }

    public List<OrderDetailedView> getOrdersByStatus(String statusFilter) {
        List<OrderDetailedView> result = new ArrayList<>();
        String sql =
                "SELECT " +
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
                "WHERE ro.status = ? " +
                "ORDER BY ro.order_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, statusFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timestamp ordTs = rs.getTimestamp("order_date");
                    Timestamp compTs = rs.getTimestamp("completion_date");

                    result.add(new OrderDetailedView(
                            rs.getInt("order_id"),
                            rs.getString("client_name"),
                            rs.getString("client_phone"),
                            rs.getString("device_type"),
                            rs.getString("device_model"),
                            rs.getString("issue_description"),
                            rs.getString("technician_name"),
                            ordTs != null ? ordTs.toLocalDateTime() : null,
                            compTs != null ? compTs.toLocalDateTime() : null,
                            rs.getString("status"),
                            rs.getBigDecimal("estimated_cost")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка виконання фільтрованого запиту: " + e.getMessage());
        }
        return result;
    }

    public List<OrderDetailedView> getOrdersWithCostAbove(BigDecimal minCost) {
        List<OrderDetailedView> result = new ArrayList<>();
        String sql =
                "SELECT " +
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
                "WHERE ro.estimated_cost >= ? " +
                "ORDER BY ro.estimated_cost DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, minCost);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timestamp ordTs = rs.getTimestamp("order_date");
                    Timestamp compTs = rs.getTimestamp("completion_date");

                    result.add(new OrderDetailedView(
                            rs.getInt("order_id"),
                            rs.getString("client_name"),
                            rs.getString("client_phone"),
                            rs.getString("device_type"),
                            rs.getString("device_model"),
                            rs.getString("issue_description"),
                            rs.getString("technician_name"),
                            ordTs != null ? ordTs.toLocalDateTime() : null,
                            compTs != null ? compTs.toLocalDateTime() : null,
                            rs.getString("status"),
                            rs.getBigDecimal("estimated_cost")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка виконання фільтрації за ціною: " + e.getMessage());
        }
        return result;
    }

    public List<TechnicianStats> getTechnicianStatistics() {
        List<TechnicianStats> stats = new ArrayList<>();
        String sql =
                "SELECT " +
                "    t.technician_id, " +
                "    t.first_name || ' ' || t.last_name AS technician_name, " +
                "    t.specialization, " +
                "    COUNT(ro.order_id) AS total_orders, " +
                "    COALESCE(SUM(ro.estimated_cost), 0) AS total_revenue, " +
                "    COALESCE(ROUND(AVG(ro.estimated_cost), 2), 0) AS avg_cost " +
                "FROM technicians t " +
                "LEFT JOIN repair_orders ro ON t.technician_id = ro.technician_id " +
                "GROUP BY t.technician_id, t.first_name, t.last_name, t.specialization " +
                "ORDER BY total_orders DESC, total_revenue DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                stats.add(new TechnicianStats(
                        rs.getInt("technician_id"),
                        rs.getString("technician_name"),
                        rs.getString("specialization"),
                        rs.getInt("total_orders"),
                        rs.getBigDecimal("total_revenue"),
                        rs.getBigDecimal("avg_cost")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка агрегатного запиту статистики майстрів: " + e.getMessage());
        }
        return stats;
    }

    private RepairOrder mapRow(ResultSet rs) throws SQLException {
        Timestamp ordTs = rs.getTimestamp("order_date");
        Timestamp compTs = rs.getTimestamp("completion_date");

        return new RepairOrder(
                rs.getInt("order_id"),
                rs.getInt("client_id"),
                rs.getInt("type_id"),
                rs.getInt("technician_id"),
                rs.getString("device_model"),
                rs.getString("issue_description"),
                ordTs != null ? ordTs.toLocalDateTime() : null,
                compTs != null ? compTs.toLocalDateTime() : null,
                rs.getString("status"),
                rs.getBigDecimal("estimated_cost")
        );
    }
}
