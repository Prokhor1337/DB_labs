package ua.duikt.workshop.dao;

import ua.duikt.workshop.model.DeviceType;
import ua.duikt.workshop.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DeviceTypeDAO {

    public List<DeviceType> getAll() {
        List<DeviceType> list = new ArrayList<>();
        String sql = "SELECT type_id, type_name, description FROM device_types ORDER BY type_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new DeviceType(
                        rs.getInt("type_id"),
                        rs.getString("type_name"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка читання типів пристроїв: " + e.getMessage());
        }
        return list;
    }

    public Optional<DeviceType> getById(int id) {
        String sql = "SELECT type_id, type_name, description FROM device_types WHERE type_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new DeviceType(
                            rs.getInt("type_id"),
                            rs.getString("type_name"),
                            rs.getString("description")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку типу пристрою: " + e.getMessage());
        }
        return Optional.empty();
    }

    public int insert(DeviceType dt) {
        String sql = "INSERT INTO device_types (type_name, description) VALUES (?, ?) RETURNING type_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dt.getTypeName());
            ps.setString(2, dt.getDescription());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    dt.setTypeId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка додавання типу пристрою: " + e.getMessage());
        }
        return -1;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM device_types WHERE type_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка видалення типу пристрою: " + e.getMessage());
            return false;
        }
    }
}
