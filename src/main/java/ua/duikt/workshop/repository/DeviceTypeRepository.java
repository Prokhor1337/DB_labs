package ua.duikt.workshop.repository;

import org.sql2o.Connection;
import ua.duikt.workshop.model.DeviceType;
import ua.duikt.workshop.util.Sql2oManager;

import java.util.List;

public class DeviceTypeRepository {

    public List<DeviceType> getAll() {
        String sql = "SELECT type_id, type_name, description FROM device_types ORDER BY type_id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).executeAndFetch(DeviceType.class);
        }
    }

    public DeviceType getById(int id) {
        String sql = "SELECT type_id, type_name, description FROM device_types WHERE type_id = :id";
        try (Connection con = Sql2oManager.open()) {
            return con.createQuery(sql).addParameter("id", id).executeAndFetchFirst(DeviceType.class);
        }
    }
}
