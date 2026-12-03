package ua.duikt.northwind;

import org.flywaydb.core.api.MigrationInfo;
import org.flywaydb.core.api.output.MigrateResult;
import ua.duikt.northwind.dto.LateOrderEmployeeDto;
import ua.duikt.northwind.dto.ProductOrderTotalDto;
import ua.duikt.northwind.dto.SupplierPriceRangeDto;
import ua.duikt.northwind.entity.Category;
import ua.duikt.northwind.entity.Product;
import ua.duikt.northwind.repository.NorthwindOrmRepository;
import ua.duikt.northwind.util.HibernateUtil;
import ua.duikt.northwind.util.MigrationManager;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Scanner scanner = new Scanner(System.in, "UTF-8");
    private static final NorthwindOrmRepository repository = new NorthwindOrmRepository();

    public static void main(String[] args) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        System.out.println("Застосування міграцій бази даних Northwind (Flyway)...");
        MigrateResult migrateResult = MigrationManager.migrate();
        String currentVer = migrateResult.targetSchemaVersion != null
                ? migrateResult.targetSchemaVersion
                : migrateResult.initialSchemaVersion;
        System.out.println("Міграції актуальні. Поточна версія схеми: " + currentVer);

        System.out.println("Ініціалізація Hibernate ORM (валідація моделі з БД)...");
        HibernateUtil.getSessionFactory();
        System.out.println("Підключення до БД Northwind через Hibernate ORM успішне!");

        try {
            boolean running = true;
            while (running) {
                printMainMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        runQuery3();
                        break;
                    case "2":
                        runQuery4();
                        break;
                    case "3":
                        runQuery5();
                        break;
                    case "4":
                        runQuery6();
                        break;
                    case "5":
                        showMigrationHistory();
                        break;
                    case "6":
                        showProductsWithNotes();
                        break;
                    case "7":
                        updateProductNotesMenu();
                        break;
                    case "8":
                        showCategories();
                        break;
                    case "0":
                        running = false;
                        System.out.println("Роботу програми завершено.");
                        break;
                    default:
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println("                               ГОЛОВНЕ МЕНЮ                                     ");
        System.out.println("================================================================================");
        System.out.println("1. Запит 3: Мінімальна та максимальна ціна продуктів у кожного постачальника");
        System.out.println("2. Запит 4: Замовлення, надіслані після потрібної дати, та імена працівників");
        System.out.println("3. Запит 5: Замовлені продукти із загальною кількістю менше 200");
        System.out.println("4. Запит 6: Усі назви продуктів категорії Condiments");
        System.out.println("5. Історія міграцій БД (Flyway Schema History)");
        System.out.println("6. Перегляд продуктів (включно з новою колонкою notes із міграції V2)");
        System.out.println("7. Оновити примітку (notes) для продукту через Hibernate ORM");
        System.out.println("8. Перегляд категорій продуктів");
        System.out.println("0. Вихід");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.print("Оберіть пункт меню: ");
    }

    private static void runQuery3() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println(" ЗАПИТ 3: МІНІМАЛЬНА ТА МАКСИМАЛЬНА ЦІНА ПРОДУКТІВ У КОЖНОГО ПОСТАЧАЛЬНИКА      ");
        System.out.println("================================================================================");
        List<SupplierPriceRangeDto> list = repository.getSupplierMinMaxPrices();
        System.out.printf("%-4s | %-42s | %-10s | %-10s%n", "ID", "Постачальник", "Мін. ціна", "Макс. ціна");
        System.out.println("--------------------------------------------------------------------------------");
        for (SupplierPriceRangeDto dto : list) {
            System.out.printf("%-4d | %-42s | %10.2f | %10.2f%n",
                    dto.getSupplierId(), dto.getCompanyName(), dto.getMinPrice(), dto.getMaxPrice());
        }
        System.out.println("Всього знайдено записів: " + list.size());
    }

    private static void runQuery4() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println(" ЗАПИТ 4: ЗАМОВЛЕННЯ, НАДІСЛАНІ ПІСЛЯ ПОТРІБНОЇ ДАТИ, ТА ІМЕНА ПРАЦІВНИКІВ      ");
        System.out.println("================================================================================");
        List<LateOrderEmployeeDto> list = repository.getLateShippedOrdersWithEmployees();
        System.out.printf("%-10s | %-20s | %-20s%n", "OrderID", "Ім'я", "Прізвище");
        System.out.println("--------------------------------------------------------");
        for (LateOrderEmployeeDto dto : list) {
            System.out.printf("%-10d | %-20s | %-20s%n",
                    dto.getOrderId(), dto.getFirstName(), dto.getLastName());
        }
        System.out.println("Всього знайдено записів: " + list.size());
    }

    private static void runQuery5() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println(" ЗАПИТ 5: ЗАМОВЛЕНІ ПРОДУКТИ ІЗ ЗАГАЛЬНОЮ КІЛЬКІСТЮ МЕНШЕ 200                   ");
        System.out.println("================================================================================");
        List<ProductOrderTotalDto> list = repository.getProductsWithTotalOrderedBelow(200L);
        System.out.printf("%-10s | %-34s | %-12s%n", "ProductID", "Назва продукту", "Заг. к-сть");
        System.out.println("----------------------------------------------------------------");
        for (ProductOrderTotalDto dto : list) {
            System.out.printf("%-10d | %-34s | %-12d%n",
                    dto.getProductId(), dto.getProductName(), dto.getTotalQuantity());
        }
        System.out.println("Всього знайдено записів: " + list.size());
    }

    private static void runQuery6() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println(" ЗАПИТ 6: УСІ НАЗВИ ПРОДУКТІВ КАТЕГОРІЇ CONDIMENTS (CRITERIA API)               ");
        System.out.println("================================================================================");
        List<String> names = repository.getProductNamesByCategory("Condiments");
        System.out.printf("%-4s | %-40s%n", "№", "Назва продукту");
        System.out.println("------------------------------------------------");
        int idx = 1;
        for (String name : names) {
            System.out.printf("%-4d | %-40s%n", idx++, name);
        }
        System.out.println("Всього знайдено записів: " + names.size());
    }

    private static void showMigrationHistory() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println(" ІСТОРІЯ МІГРАЦІЙ БАЗИ ДАНИХ (FLYWAY)                                           ");
        System.out.println("================================================================================");
        MigrationInfo[] infos = MigrationManager.getMigrationHistory();
        System.out.printf("%-8s | %-30s | %-38s | %-10s%n", "Версія", "Опис", "Скрипт", "Статус");
        System.out.println("-----------------------------------------------------------------------------------------------");
        for (MigrationInfo info : infos) {
            String ver = info.getVersion() != null ? info.getVersion().getVersion() : "-";
            System.out.printf("%-8s | %-30s | %-38s | %-10s%n",
                    ver, info.getDescription(), info.getScript(), info.getState().getDisplayName());
        }
    }

    private static void showProductsWithNotes() {
        System.out.println();
        System.out.printf("%-4s | %-32s | %-14s | %-10s | %-28s%n",
                "ID", "Назва продукту", "Категорія", "Ціна", "Примітка (notes)");
        System.out.println("----------------------------------------------------------------------------------------------------");
        List<Product> products = repository.getProducts(10);
        for (Product p : products) {
            String cat = p.getCategory() != null ? p.getCategory().getCategoryName() : "-";
            String note = p.getNotes() != null ? p.getNotes() : "-";
            System.out.printf("%-4d | %-32s | %-14s | %10.2f | %-28s%n",
                    p.getProductId(), p.getProductName(), cat, p.getUnitPrice(), note);
        }
    }

    private static void updateProductNotesMenu() {
        System.out.println();
        System.out.print("Введіть ProductID (наприклад, 1): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Product p = repository.getProductById(id);
        if (p == null) {
            System.out.println("Продукт з ID " + id + " не знайдено.");
            return;
        }
        System.out.println("Обрано продукт: " + p.getProductName() + " (поточна примітка: " + (p.getNotes() != null ? p.getNotes() : "-") + ")");
        System.out.print("Введіть нову примітку (notes): ");
        String note = scanner.nextLine().trim();
        boolean ok = repository.updateProductNotes(id, note);
        System.out.println(ok ? "Примітку успішно збережено через Hibernate ORM!" : "Не вдалося оновити продукт.");
    }

    private static void showCategories() {
        System.out.println();
        System.out.printf("%-4s | %-20s | %-50s%n", "ID", "Назва категорії", "Опис");
        System.out.println("--------------------------------------------------------------------------------");
        List<Category> list = repository.getAllCategories();
        for (Category c : list) {
            System.out.printf("%-4d | %-20s | %-50s%n", c.getCategoryId(), c.getCategoryName(), c.getDescription());
        }
    }
}
