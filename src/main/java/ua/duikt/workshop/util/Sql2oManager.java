package ua.duikt.workshop.util;

import org.sql2o.Connection;
import org.sql2o.Sql2o;

import java.util.HashMap;
import java.util.Map;

public class Sql2oManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/repair_workshop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    private static final Sql2o sql2o;

    static {
        sql2o = new Sql2o(URL, USER, PASSWORD);

        Map<String, String> mappings = new HashMap<>();
        mappings.put("client_id", "clientId");
        mappings.put("first_name", "firstName");
        mappings.put("last_name", "lastName");
        mappings.put("registration_date", "registrationDate");

        mappings.put("type_id", "typeId");
        mappings.put("type_name", "typeName");

        mappings.put("technician_id", "technicianId");
        mappings.put("hire_date", "hireDate");

        mappings.put("order_id", "orderId");
        mappings.put("device_model", "deviceModel");
        mappings.put("issue_description", "issueDescription");
        mappings.put("order_date", "orderDate");
        mappings.put("completion_date", "completionDate");
        mappings.put("estimated_cost", "estimatedCost");

        mappings.put("part_id", "partId");
        mappings.put("part_name", "partName");
        mappings.put("unit_price", "unitPrice");

        mappings.put("client_name", "clientName");
        mappings.put("client_phone", "clientPhone");
        mappings.put("device_type", "deviceType");
        mappings.put("technician_name", "technicianName");
        mappings.put("orders_count", "ordersCount");
        mappings.put("total_cost", "totalCost");
        mappings.put("avg_cost", "avgCost");

        sql2o.setDefaultColumnMappings(mappings);
    }

    public static Sql2o getSql2o() {
        return sql2o;
    }

    public static Connection open() {
        return sql2o.open();
    }

    public static Connection beginTransaction() {
        return sql2o.beginTransaction();
    }

    public static boolean testConnection() {
        try (Connection con = open()) {
            Integer val = con.createQuery("SELECT 1").executeScalar(Integer.class);
            return val != null && val == 1;
        } catch (Exception e) {
            System.err.println("Помилка підключення до БД: " + e.getMessage());
            return false;
        }
    }
}
