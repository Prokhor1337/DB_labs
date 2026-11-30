package ua.duikt.workshop.dao;

import ua.duikt.workshop.model.SparePart;
import ua.duikt.workshop.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SparePartDAO {

    public List<SparePart> getAll() {
        List<SparePart> list = new ArrayList<>();
        String sql = "SELECT part_id, order_id, part_name, quantity, unit_price FROM spare_parts ORDER BY part_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new SparePart(
                        rs.getInt("part_id"),
                        rs.getInt("order_id"),
                        rs.getString("part_name"),
                        rs.getInt("quantity"),
                        rs.getBigDecimal("unit_price")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка читання запчастин: " + e.getMessage());
        }
        return list;
    }

    public List<SparePart> getByOrderId(int orderId) {
        List<SparePart> list = new ArrayList<>();
        String sql = "SELECT part_id, order_id, part_name, quantity, unit_price FROM spare_parts WHERE order_id = ? ORDER BY part_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SparePart(
                            rs.getInt("part_id"),
                            rs.getInt("order_id"),
                            rs.getString("part_name"),
                            rs.getInt("quantity"),
                            rs.getBigDecimal("unit_price")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку запчастин за замовленням: " + e.getMessage());
        }
        return list;
    }

    public int insert(SparePart sp) {
        String sql = "INSERT INTO spare_parts (order_id, part_name, quantity, unit_price) VALUES (?, ?, ?, ?) RETURNING part_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sp.getOrderId());
            ps.setString(2, sp.getPartName());
            ps.setInt(3, sp.getQuantity());
            ps.setBigDecimal(4, sp.getUnitPrice());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    sp.setPartId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка додавання запчастини: " + e.getMessage());
        }
        return -1;
    }

    public boolean delete(int partId) {
        String sql = "DELETE FROM spare_parts WHERE part_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, partId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка видалення запчастини: " + e.getMessage());
            return false;
        }
    }

    public BigDecimal getTotalPartsCostByOrder(int orderId) {
        String sql = "SELECT COALESCE(SUM(quantity * unit_price), 0) AS total_parts FROM spare_parts WHERE order_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("total_parts");
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка розрахунку вартості запчастин: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }
}
