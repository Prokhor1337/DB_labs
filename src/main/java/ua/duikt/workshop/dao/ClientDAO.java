package ua.duikt.workshop.dao;

import ua.duikt.workshop.model.Client;
import ua.duikt.workshop.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClientDAO {

    public List<Client> getAll() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT client_id, first_name, last_name, phone, email, registration_date FROM clients ORDER BY client_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clients.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Помилка читання клієнтів: " + e.getMessage());
        }
        return clients;
    }

    public Optional<Client> getById(int id) {
        String sql = "SELECT client_id, first_name, last_name, phone, email, registration_date FROM clients WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка пошуку клієнта за ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    public int insert(Client client) {
        String sql = "INSERT INTO clients (first_name, last_name, phone, email, registration_date) VALUES (?, ?, ?, ?, ?) RETURNING client_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getFirstName());
            ps.setString(2, client.getLastName());
            ps.setString(3, client.getPhone());
            ps.setString(4, client.getEmail());
            ps.setDate(5, Date.valueOf(client.getRegistrationDate()));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    client.setClientId(generatedId);
                    return generatedId;
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка додавання клієнта: " + e.getMessage());
        }
        return -1;
    }

    public boolean update(Client client) {
        String sql = "UPDATE clients SET first_name = ?, last_name = ?, phone = ?, email = ? WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getFirstName());
            ps.setString(2, client.getLastName());
            ps.setString(3, client.getPhone());
            ps.setString(4, client.getEmail());
            ps.setInt(5, client.getClientId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка оновлення клієнта: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM clients WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Помилка видалення клієнта: " + e.getMessage());
            return false;
        }
    }

    private Client mapRow(ResultSet rs) throws SQLException {
        Date regDate = rs.getDate("registration_date");
        return new Client(
                rs.getInt("client_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("phone"),
                rs.getString("email"),
                regDate != null ? regDate.toLocalDate() : null
        );
    }
}
