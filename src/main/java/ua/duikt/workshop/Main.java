package ua.duikt.workshop;

import ua.duikt.workshop.model.*;
import ua.duikt.workshop.repository.*;
import ua.duikt.workshop.util.Sql2oManager;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in, "UTF-8");
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    private static final ClientRepository clientRepo = new ClientRepository();
    private static final DeviceTypeRepository deviceTypeRepo = new DeviceTypeRepository();
    private static final TechnicianRepository technicianRepo = new TechnicianRepository();
    private static final RepairOrderRepository orderRepo = new RepairOrderRepository();
    private static final SparePartRepository sparePartRepo = new SparePartRepository();

    public static void main(String[] args) {
        System.out.println("Підключення до бази даних PostgreSQL (repair_workshop_db) через Micro ORM Sql2o...");
        if (!Sql2oManager.testConnection()) {
            System.err.println("Помилка: не вдалося підключитися до бази даних. Перевірте з'єднання.");
            return;
        }
        System.out.println("Успішне підключення до бази даних!");

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewAllTablesMenu();
                    break;
                case "2":
                    crudMenu();
                    break;
                case "3":
                    specialQueriesMenu();
                    break;
                case "0":
                    running = false;
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("================================================================================");
        System.out.println("                               ГОЛОВНЕ МЕНЮ                                     ");
        System.out.println("================================================================================");
        System.out.println("1. Перегляд таблиць бази даних");
        System.out.println("2. CRUD операції над сутностями (Створення, Оновлення, Видалення)");
        System.out.println("3. Спеціальні SQL-запити (JOIN, Фільтрація WHERE, Агрегатні функції GROUP BY)");
        System.out.println("0. Вихід");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.print("Оберіть пункт меню: ");
    }

    private static void viewAllTablesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("------------------------ ПЕРЕГЛЯД ТАБЛИЦЬ БАЗИ ДАНИХ ---------------------------");
            System.out.println("1. Клієнти (clients)");
            System.out.println("2. Типи техніки (device_types)");
            System.out.println("3. Майстри (technicians)");
            System.out.println("4. Замовлення на ремонт (repair_orders)");
            System.out.println("5. Запасні частини (spare_parts)");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть таблицю: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayClients();
                    break;
                case "2":
                    displayDeviceTypes();
                    break;
                case "3":
                    displayTechnicians();
                    break;
                case "4":
                    displayOrders();
                    break;
                case "5":
                    displaySpareParts();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void crudMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("----------------------------- CRUD ОПЕРАЦІЇ -----------------------------------");
            System.out.println("1. Додати нового клієнта (CREATE)");
            System.out.println("2. Оновити контакти клієнта (UPDATE)");
            System.out.println("3. Видалити клієнта (DELETE)");
            System.out.println("4. Додати нове замовлення на ремонт (CREATE)");
            System.out.println("5. Оновити статус та вартість замовлення (UPDATE)");
            System.out.println("6. Видалити замовлення (DELETE)");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть операцію: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    createClient();
                    break;
                case "2":
                    updateClient();
                    break;
                case "3":
                    deleteClient();
                    break;
                case "4":
                    createOrder();
                    break;
                case "5":
                    updateOrder();
                    break;
                case "6":
                    deleteOrder();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void specialQueriesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--------------------------- СПЕЦІАЛЬНІ SQL-ЗАПИТИ ------------------------------");
            System.out.println("1. Запит з об'єднанням таблиць (INNER JOIN 4-х таблиць) [Завдання 2.2.1]");
            System.out.println("2. Запит з фільтрацією даних за статусом (WHERE) [Завдання 2.2.2]");
            System.out.println("3. Запит з агрегатними функціями та групуванням (GROUP BY) [Завдання 2.2.3]");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть запит: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    executeJoinQuery();
                    break;
                case "2":
                    executeFilterQuery();
                    break;
                case "3":
                    executeAggregateQuery();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void displayClients() {
        List<Client> clients = clientRepo.getAll();
        System.out.println();
        System.out.printf("%-4s | %-22s | %-16s | %-26s | %-12s%n", "ID", "ПІБ Клієнта", "Телефон", "Email", "Дата реєстр.");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Client c : clients) {
            String reg = c.getRegistrationDate() != null ? dateFormat.format(c.getRegistrationDate()) : "-";
            System.out.printf("%-4d | %-22s | %-16s | %-26s | %-12s%n",
                    c.getClientId(), c.getFullName(), c.getPhone(), c.getEmail(), reg);
        }
    }

    private static void displayDeviceTypes() {
        List<DeviceType> types = deviceTypeRepo.getAll();
        System.out.println();
        System.out.printf("%-4s | %-20s | %-45s%n", "ID", "Тип пристрою", "Опис категорії");
        System.out.println("--------------------------------------------------------------------------------");
        for (DeviceType t : types) {
            System.out.printf("%-4d | %-20s | %-45s%n", t.getTypeId(), t.getTypeName(), t.getDescription());
        }
    }

    private static void displayTechnicians() {
        List<Technician> list = technicianRepo.getAll();
        System.out.println();
        System.out.printf("%-4s | %-22s | %-22s | %-16s | %-12s%n", "ID", "ПІБ Майстра", "Спеціалізація", "Телефон", "Дата прийому");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Technician t : list) {
            String hire = t.getHireDate() != null ? dateFormat.format(t.getHireDate()) : "-";
            System.out.printf("%-4d | %-22s | %-22s | %-16s | %-12s%n",
                    t.getTechnicianId(), t.getFullName(), t.getSpecialization(), t.getPhone(), hire);
        }
    }

    private static void displayOrders() {
        List<RepairOrder> orders = orderRepo.getAll();
        System.out.println();
        System.out.printf("%-4s | %-4s | %-4s | %-4s | %-20s | %-14s | %-12s | %-10s%n",
                "ID", "Кл-т", "Тип", "Май", "Модель", "Дата", "Статус", "Вартість");
        System.out.println("---------------------------------------------------------------------------------------------");
        for (RepairOrder o : orders) {
            String date = o.getOrderDate() != null ? dateFormat.format(o.getOrderDate()) : "-";
            System.out.printf("%-4d | %-4d | %-4d | %-4d | %-20s | %-14s | %-12s | %10.2f грн%n",
                    o.getOrderId(), o.getClientId(), o.getTypeId(), o.getTechnicianId(),
                    o.getDeviceModel(), date, o.getStatus(), o.getEstimatedCost());
        }
    }

    private static void displaySpareParts() {
        List<SparePart> parts = sparePartRepo.getAll();
        System.out.println();
        System.out.printf("%-4s | %-8s | %-32s | %-6s | %-12s%n", "ID", "Замовл.", "Назва деталі", "К-сть", "Ціна за од.");
        System.out.println("-------------------------------------------------------------------------------");
        for (SparePart p : parts) {
            String ord = p.getOrderId() != null ? String.valueOf(p.getOrderId()) : "-";
            System.out.printf("%-4d | %-8s | %-32s | %-6d | %10.2f грн%n",
                    p.getPartId(), ord, p.getPartName(), p.getQuantity(), p.getUnitPrice());
        }
    }

    private static void createClient() {
        System.out.println();
        System.out.println("--- Додавання нового клієнта ---");
        System.out.print("Ім'я: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Прізвище: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Телефон (+380...): ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        Client client = new Client(firstName, lastName, phone, email, new Date());
        int id = clientRepo.create(client);
        if (id > 0) {
            System.out.println("Клієнта успішно створено з ID: " + id);
        } else {
            System.out.println("Помилка створення клієнта.");
        }
    }

    private static void updateClient() {
        System.out.println();
        System.out.println("--- Оновлення даних клієнта ---");
        System.out.print("Введіть ID клієнта: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Client client = clientRepo.getById(id);
        if (client == null) {
            System.out.println("Клієнта з ID " + id + " не знайдено.");
            return;
        }

        System.out.print("Новий телефон (поточний: " + client.getPhone() + "): ");
        String phone = scanner.nextLine().trim();
        if (!phone.isEmpty()) client.setPhone(phone);

        System.out.print("Новий email (поточний: " + client.getEmail() + "): ");
        String email = scanner.nextLine().trim();
        if (!email.isEmpty()) client.setEmail(email);

        boolean updated = clientRepo.update(client);
        System.out.println(updated ? "Дані клієнта оновлено!" : "Не вдалося оновити дані.");
    }

    private static void deleteClient() {
        System.out.println();
        System.out.println("--- Видалення клієнта ---");
        System.out.print("Введіть ID клієнта для видалення: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean deleted = clientRepo.delete(id);
        System.out.println(deleted ? "Клієнта успішно видалено!" : "Помилка видалення клієнта.");
    }

    private static void createOrder() {
        System.out.println();
        System.out.println("--- Створення нового замовлення на ремонт ---");
        System.out.print("ID клієнта: ");
        int clientId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("ID типу техніки: ");
        int typeId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("ID призначеного майстра: ");
        int techId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Модель пристрою: ");
        String model = scanner.nextLine().trim();
        System.out.print("Опис проблеми: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Орієнтовна вартість (грн): ");
        BigDecimal cost = new BigDecimal(scanner.nextLine().trim());

        RepairOrder order = new RepairOrder(clientId, typeId, techId, model, desc, new Date(), "Прийнято", cost);
        int orderId = orderRepo.create(order);
        if (orderId > 0) {
            System.out.println("Замовлення успішно зареєстровано з номером: " + orderId);
        } else {
            System.out.println("Помилка створення замовлення.");
        }
    }

    private static void updateOrder() {
        System.out.println();
        System.out.println("--- Оновлення замовлення ---");
        System.out.print("Введіть номер замовлення (ID): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        RepairOrder order = orderRepo.getById(id);
        if (order == null) {
            System.out.println("Замовлення не знайдено.");
            return;
        }

        System.out.println("Поточний статус: " + order.getStatus() + ", вартість: " + order.getEstimatedCost() + " грн");
        System.out.print("Новий статус (В процесі / Завершено / тощо): ");
        String status = scanner.nextLine().trim();
        if (!status.isEmpty()) {
            order.setStatus(status);
            if ("Завершено".equalsIgnoreCase(status) || "Видано".equalsIgnoreCase(status)) {
                order.setCompletionDate(new Date());
            }
        }

        System.out.print("Нова вартість (Enter щоб залишити без змін): ");
        String costStr = scanner.nextLine().trim();
        if (!costStr.isEmpty()) {
            order.setEstimatedCost(new BigDecimal(costStr));
        }

        boolean updated = orderRepo.update(order);
        System.out.println(updated ? "Замовлення успішно оновлено!" : "Не вдалося оновити замовлення.");
    }

    private static void deleteOrder() {
        System.out.println();
        System.out.println("--- Видалення замовлення ---");
        System.out.print("Введіть ID замовлення: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean deleted = orderRepo.delete(id);
        System.out.println(deleted ? "Замовлення видалено!" : "Помилка видалення замовлення.");
    }

    private static void executeJoinQuery() {
        System.out.println();
        System.out.println("==========================================================================================");
        System.out.println(" ЗАВДАННЯ 2.2.1: ЗАПИТ З ОБ'ЄДНАННЯМ ТАБЛИЦЬ (INNER JOIN: orders, clients, types, techs) ");
        System.out.println("==========================================================================================");
        List<OrderDetailedView> list = orderRepo.getDetailedOrders();
        System.out.printf("%-4s | %-18s | %-14s | %-14s | %-18s | %-18s | %-12s | %-10s%n",
                "ID", "Клієнт", "Телефон", "Тип", "Модель", "Майстер", "Статус", "Вартість");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        for (OrderDetailedView v : list) {
            System.out.printf("%-4d | %-18s | %-14s | %-14s | %-18s | %-18s | %-12s | %10.2f грн%n",
                    v.getOrderId(), v.getClientName(), v.getClientPhone(), v.getDeviceType(),
                    v.getDeviceModel(), v.getTechnicianName(), v.getStatus(), v.getEstimatedCost());
        }
        System.out.println("Всього знайдено записів: " + list.size());
    }

    private static void executeFilterQuery() {
        System.out.println();
        System.out.println("==========================================================================================");
        System.out.println(" ЗАВДАННЯ 2.2.2: ЗАПИТ З ФІЛЬТРАЦІЄЮ ДАНИХ (WHERE status = :status)                      ");
        System.out.println("==========================================================================================");
        System.out.println("Доступні статуси в БД: В діагностиці, В роботі, Готово, Видано клієнту");
        System.out.print("Введіть статус для фільтрації: ");
        String status = scanner.nextLine().trim();
        if (status.isEmpty()) {
            status = "В роботі";
            System.out.println("Вибрано статус за замовчуванням: " + status);
        }

        List<OrderDetailedView> list = orderRepo.getOrdersByStatus(status);
        if (list.isEmpty()) {
            System.out.println("Замовлень зі статусом \"" + status + "\" не знайдено.");
        } else {
            System.out.printf("%-4s | %-18s | %-14s | %-14s | %-18s | %-18s | %-12s | %-10s%n",
                    "ID", "Клієнт", "Телефон", "Тип", "Модель", "Майстер", "Статус", "Вартість");
            System.out.println("----------------------------------------------------------------------------------------------------------------------");
            for (OrderDetailedView v : list) {
                System.out.printf("%-4d | %-18s | %-14s | %-14s | %-18s | %-18s | %-12s | %10.2f грн%n",
                        v.getOrderId(), v.getClientName(), v.getClientPhone(), v.getDeviceType(),
                        v.getDeviceModel(), v.getTechnicianName(), v.getStatus(), v.getEstimatedCost());
            }
            System.out.println("Знайдено замовлень: " + list.size());
        }
    }

    private static void executeAggregateQuery() {
        System.out.println();
        System.out.println("==========================================================================================");
        System.out.println(" ЗАВДАННЯ 2.2.3: АГРЕГАТНІ ФУНКЦІЇ ТА ГРУПУВАННЯ (GROUP BY, COUNT, SUM, AVG)            ");
        System.out.println("==========================================================================================");
        List<TechnicianStats> stats = orderRepo.getTechnicianStatistics();
        System.out.printf("%-4s | %-22s | %-22s | %-8s | %-16s | %-16s%n",
                "ID", "Майстер", "Спеціалізація", "Замовл.", "Сума замовлень", "Сер. вартість");
        System.out.println("------------------------------------------------------------------------------------------------------");
        for (TechnicianStats s : stats) {
            System.out.printf("%-4d | %-22s | %-22s | %-8d | %14.2f грн | %14.2f грн%n",
                    s.getTechnicianId(), s.getTechnicianName(), s.getSpecialization(),
                    s.getOrdersCount(), s.getTotalCost(), s.getAvgCost());
        }
    }
}
