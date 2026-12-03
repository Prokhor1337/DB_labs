package ua.duikt.northwind.util;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationInfo;
import org.flywaydb.core.api.output.MigrateResult;

public class MigrationManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/northwind";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    private static Flyway buildFlyway() {
        return Flyway.configure()
                .dataSource(URL, USER, PASSWORD)
                .locations("classpath:db/migration")
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .load();
    }

    public static MigrateResult migrate() {
        return buildFlyway().migrate();
    }

    public static MigrationInfo[] getMigrationHistory() {
        return buildFlyway().info().all();
    }
}
