package ua.duikt.workshop.repository;

import org.sql2o.Connection;
import ua.duikt.workshop.model.Client;
import ua.duikt.workshop.util.Sql2oManager;

import java.util.List;

public class ClientRepository {

    public List<Client> getAll() {
        String sql = "SELECT client_id, first_name, last_name, phone, email, registration_date FROM clients ORDER BY client_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(Client.class);
        }
    }

    public Client getById(int id) {
        String sql = "SELECT client_id, first_name, last_name, phone, email, registration_date FROM clients WHERE client_id = :id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).addParameter("id", id).executeAndFetchFirst(Client.class);
        }
    }

    public int create(Client client) {
        String sql = "INSERT INTO clients (first_name, last_name, phone, email, registration_date) " +
                     "VALUES (:firstName, :lastName, :phone, :email, :registrationDate)";
        try (Connection con = Sql2oManager.open()) {
            Object key = con.createQuery(sql, true)
                    .bind(client)
                    .executeUpdate()
                    .getKey();
            return key != null ? ((Number) key).intValue() : 0;
        }
    }

    public boolean update(Client client) {
        String sql = "UPDATE clients SET first_name = :firstName, last_name = :lastName, " +
                     "phone = :phone, email = :email WHERE client_id = :clientId";
        try (Connection con = Sql2oManager.open()) {
            int rows = con.createQuery(sql).bind(client).executeUpdate().getResult();
            return rows > 0;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM clients WHERE client_id = :id";
        try (Connection con = Sql2oManager.open()) {
            int rows = con.createQuery(sql).addParameter("id", id).executeUpdate().getResult();
            return rows > 0;
        }
    }
}
