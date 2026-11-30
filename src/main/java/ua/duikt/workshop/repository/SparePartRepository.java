package ua.duikt.workshop.repository;

import org.sql2o.Connection;
import ua.duikt.workshop.model.SparePart;
import ua.duikt.workshop.util.Sql2oManager;

import java.util.List;

public class SparePartRepository {

    public List<SparePart> getAll() {
        String sql = "SELECT part_id, order_id, part_name, quantity, unit_price FROM spare_parts ORDER BY part_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(SparePart.class);
        }
    }

    public List<SparePart> getByOrderId(int orderId) {
        String sql = "SELECT part_id, order_id, part_name, quantity, unit_price FROM spare_parts WHERE order_id = :orderId ORDER BY part_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).addParameter("orderId", orderId).executeAndFetch(SparePart.class);
        }
    }
}
