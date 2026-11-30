package ua.duikt.workshop.repository;

import org.sql2o.Connection;
import ua.duikt.workshop.model.Technician;
import ua.duikt.workshop.util.Sql2oManager;

import java.util.List;

public class TechnicianRepository {

    public List<Technician> getAll() {
        String sql = "SELECT technician_id, first_name, last_name, specialization, phone, hire_date FROM technicians ORDER BY technician_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(Technician.class);
        }
    }

    public Technician getById(int id) {
        String sql = "SELECT technician_id, first_name, last_name, specialization, phone, hire_date FROM technicians WHERE technician_id = :id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).addParameter("id", id).executeAndFetchFirst(Technician.class);
        }
    }
}
