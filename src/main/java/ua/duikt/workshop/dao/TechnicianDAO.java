package ua.duikt.workshop.dao;

import ua.duikt.workshop.model.Technician;
import ua.duikt.workshop.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TechnicianDAO {

    public List<Technician> getAll() {
        List<Technician> list = new ArrayList<>();
        String sql = "SELECT technician_id, first_name, last_name, specialization, phone, hire_date FROM technicians ORDER BY technician_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Помилка читання майстрів: " + e.getMessage());
        }
        return list;
    }

    public Optional<Technician> getById(int id) {
        String sql = "SELECT technician_id, first_name, last_name, specialization, phone, hire_date FROM technicians WHERE technician_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку майстра: " + e.getMessage());
        }
        return Optional.empty();
    }

    public int insert(Technician t) {
        String sql = "INSERT INTO technicians (first_name, last_name, specialization, phone, hire_date) VALUES (?, ?, ?, ?, ?) RETURNING technician_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getFirstName());
            ps.setString(2, t.getLastName());
            ps.setString(3, t.getSpecialization());
            ps.setString(4, t.getPhone());
            ps.setDate(5, Date.valueOf(t.getHireDate()));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    t.setTechnicianId(id);
                    return id;
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка додавання майстра: " + e.getMessage());
        }
        return -1;
    }

    public boolean update(Technician t) {
        String sql = "UPDATE technicians SET first_name = ?, last_name = ?, specialization = ?, phone = ? WHERE technician_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getFirstName());
            ps.setString(2, t.getLastName());
            ps.setString(3, t.getSpecialization());
            ps.setString(4, t.getPhone());
            ps.setInt(5, t.getTechnicianId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка оновлення майстра: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM technicians WHERE technician_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка видалення майстра: " + e.getMessage());
            return false;
        }
    }

    private Technician mapRow(ResultSet rs) throws SQLException {
        Date hireDate = rs.getDate("hire_date");
        return new Technician(
                rs.getInt("technician_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("specialization"),
                rs.getString("phone"),
                hireDate != null ? hireDate.toLocalDate() : null
        );
    }
}
