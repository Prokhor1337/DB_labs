package ua.duikt.workshop;

import ua.duikt.workshop.dao.*;
import ua.duikt.workshop.model.*;
import ua.duikt.workshop.util.DatabaseConnection;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ClientDAO clientDAO = new ClientDAO();
    private static final DeviceTypeDAO deviceTypeDAO = new DeviceTypeDAO();
    private static final TechnicianDAO technicianDAO = new TechnicianDAO();
    private static final RepairOrderDAO orderDAO = new RepairOrderDAO();
    private static final SparePartDAO sparePartDAO = new SparePartDAO();

    public static void main(String[] args) {
        System.out.print("Підключення до PostgreSQL (repair_workshop_db)... ");
        if (DatabaseConnection.testConnection()) {
            System.out.println("[УСПІШНО ПІДКЛЮЧЕНО]\n");
        } else {
            System.out.println("[ПОМИЛКА ПІДКЛЮЧЕННЯ]");
            System.out.println("Перевірте, чи запущена служба PostgreSQL на порту 5432.");
            return;
        }

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> showAllTablesOverview();
                case "2" -> handleClientsMenu();
                case "3" -> handleOrdersMenu();
                case "4" -> handleSparePartsMenu();
                case "5" -> handleTechniciansMenu();
                case "6" -> executeJoinQuery();
                case "7" -> executeFilterQuery();
                case "8" -> executeAggregateQuery();
                case "0" -> {
                    running = false;
                    System.out.println("\nРоботу програми завершено. До побачення!");
                }
                default -> System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n---------------------------------- ГОЛОВНЕ МЕНЮ ----------------------------------");
        System.out.println("  [1] Загальний огляд усіх 5 таблиць БД (SELECT * FROM all tables)");
        System.out.println("  [2] CRUD: Управління клієнтами (Clients: Create, Read, Update, Delete)");
        System.out.println("  [3] CRUD: Управління замовленнями (Repair Orders: Create, Read, Update, Delete)");
        System.out.println("  [4] CRUD: Управління запчастинами (Spare Parts: Create, Read, Delete, Sum)");
        System.out.println("  [5] CRUD: Управління майстрами (Technicians: Create, Read, Update)");
        System.out.println("------------------------- СПЕЦІАЛЬНІ ЗАПИТИ (ЗАВДАННЯ 2.2) ------------------------");
        System.out.println("  [6] Завдання 2.2.1: Запит з об'єднанням таблиць (INNER JOIN 4-х таблиць)");
        System.out.println("  [7] Завдання 2.2.2: Запит з фільтрацією (WHERE за статусом або ціною)");
        System.out.println("  [8] Завдання 2.2.3: Запит з агрегатними функціями (GROUP BY, COUNT, SUM, AVG)");
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("  [0] Вихід із програми");
        System.out.print("Оберіть пункт меню -> ");
    }

    private static void showAllTablesOverview() {
        System.out.println("\n=========================== 1. ТАБЛИЦЯ: ТИПИ ПРИСТРОЇВ ===========================");
        deviceTypeDAO.getAll().forEach(System.out::println);

        System.out.println("\n============================== 2. ТАБЛИЦЯ: МАЙСТРИ ===============================");
        technicianDAO.getAll().forEach(System.out::println);

        System.out.println("\n============================== 3. ТАБЛИЦЯ: КЛІЄНТИ ===============================");
        clientDAO.getAll().forEach(System.out::println);

        System.out.println("\n======================== 4. ТАБЛИЦЯ: ЗАМОВЛЕННЯ НА РЕМОНТ ========================");
        orderDAO.getAll().forEach(System.out::println);

        System.out.println("\n============================ 5. ТАБЛИЦЯ: ЗАПЧАСТИНИ ==============================");
        sparePartDAO.getAll().forEach(System.out::println);
    }

    private static void handleClientsMenu() {
        System.out.println("\n--- [2] МЕНЮ КЛІЄНТІВ (CRUD) ---");
        System.out.println("1. Переглянути список усіх клієнтів (READ)");
        System.out.println("2. Знайти клієнта за ID (READ)");
        System.out.println("3. Додати нового клієнта (CREATE / INSERT)");
        System.out.println("4. Оновити дані клієнта (UPDATE)");
        System.out.println("5. Видалити клієнта за ID (DELETE)");
        System.out.println("0. Назад");
        System.out.print("Вибір -> ");

        String op = scanner.nextLine().trim();
        switch (op) {
            case "1" -> {
                System.out.println("\nСПИСОК КЛІЄНТІВ:");
                clientDAO.getAll().forEach(System.out::println);
            }
            case "2" -> {
                System.out.print("Введіть ID клієнта: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                Optional<Client> client = clientDAO.getById(id);
                if (client.isPresent()) {
                    System.out.println("Знайдено: " + client.get());
                } else {
                    System.out.println("Клієнта з ID " + id + " не знайдено.");
                }
            }
            case "3" -> {
                System.out.print("Ім'я: ");
                String fn = scanner.nextLine().trim();
                System.out.print("Прізвище: ");
                String ln = scanner.nextLine().trim();
                System.out.print("Телефон (напр. +380991234567): ");
                String ph = scanner.nextLine().trim();
                System.out.print("Email (напр. user@gmail.com): ");
                String em = scanner.nextLine().trim();

                Client newClient = new Client(fn, ln, ph, em);
                int generatedId = clientDAO.insert(newClient);
                if (generatedId > 0) {
                    System.out.println("Клієнта успішно додано з ID: " + generatedId);
                } else {
                    System.out.println("Не вдалося додати клієнта (перевірте унікальність телефону/пошти).");
                }
            }
            case "4" -> {
                System.out.print("Введіть ID клієнта для оновлення: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                Optional<Client> opt = clientDAO.getById(id);
                if (opt.isEmpty()) {
                    System.out.println("Клієнта з ID " + id + " не знайдено.");
                    return;
                }
                Client c = opt.get();
                System.out.print("Нове ім'я [" + c.getFirstName() + "]: ");
                String fn = scanner.nextLine().trim();
                if (!fn.isEmpty()) c.setFirstName(fn);

                System.out.print("Нове прізвище [" + c.getLastName() + "]: ");
                String ln = scanner.nextLine().trim();
                if (!ln.isEmpty()) c.setLastName(ln);

                System.out.print("Новий телефон [" + c.getPhone() + "]: ");
                String ph = scanner.nextLine().trim();
                if (!ph.isEmpty()) c.setPhone(ph);

                System.out.print("Новий email [" + c.getEmail() + "]: ");
                String em = scanner.nextLine().trim();
                if (!em.isEmpty()) c.setEmail(em);

                if (clientDAO.update(c)) {
                    System.out.println("Дані клієнта успішно оновлено!");
                } else {
                    System.out.println("Помилка під час оновлення клієнта.");
                }
            }
            case "5" -> {
                System.out.print("Введіть ID клієнта для видалення: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                if (clientDAO.delete(id)) {
                    System.out.println("Клієнта з ID " + id + " успішно видалено.");
                } else {
                    System.out.println("Не вдалося видалити клієнта (можливо, до нього прив'язані замовлення).");
                }
            }
        }
    }

    private static void handleOrdersMenu() {
        System.out.println("\n--- [3] МЕНЮ ЗАМОВЛЕНЬ НА РЕМОНТ (CRUD) ---");
        System.out.println("1. Переглянути всі замовлення (READ)");
        System.out.println("2. Створити нове замовлення (CREATE / INSERT)");
        System.out.println("3. Змінити статус замовлення (UPDATE)");
        System.out.println("4. Змінити вартість ремонту (UPDATE)");
        System.out.println("5. Видалити замовлення (DELETE)");
        System.out.println("0. Назад");
        System.out.print("Вибір -> ");

        String op = scanner.nextLine().trim();
        switch (op) {
            case "1" -> {
                System.out.println("\nСПИСОК ВСІХ ЗАМОВЛЕНЬ:");
                orderDAO.getAll().forEach(System.out::println);
            }
            case "2" -> {
                System.out.println("\nДоступні клієнти:");
                clientDAO.getAll().forEach(c -> System.out.println("  ID " + c.getClientId() + ": " + c.getFirstName() + " " + c.getLastName()));
                System.out.print("Введіть ID клієнта: ");
                int cid = Integer.parseInt(scanner.nextLine().trim());

                System.out.println("Доступні типи пристроїв:");
                deviceTypeDAO.getAll().forEach(dt -> System.out.println("  ID " + dt.getTypeId() + ": " + dt.getTypeName()));
                System.out.print("Введіть ID типу пристрою: ");
                int tid = Integer.parseInt(scanner.nextLine().trim());

                System.out.println("Доступні майстри:");
                technicianDAO.getAll().forEach(t -> System.out.println("  ID " + t.getTechnicianId() + ": " + t.getFirstName() + " " + t.getLastName()));
                System.out.print("Введіть ID майстра: ");
                int techId = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Модель пристрою (напр. iPhone 14 Pro): ");
                String model = scanner.nextLine().trim();

                System.out.print("Опис несправності: ");
                String issue = scanner.nextLine().trim();

                System.out.print("Орієнтовна вартість ремонту (грн): ");
                BigDecimal cost = new BigDecimal(scanner.nextLine().trim());

                RepairOrder order = new RepairOrder(cid, tid, techId, model, issue, "Прийнято", cost);
                int genId = orderDAO.insert(order);
                if (genId > 0) {
                    System.out.println("Замовлення успішно зареєстровано під номером #" + genId + " (Статус: Прийнято)");
                } else {
                    System.out.println("Помилка створення замовлення. Перевірте правильність введених ID.");
                }
            }
            case "3" -> {
                System.out.print("Введіть номер замовлення (order_id): ");
                int oid = Integer.parseInt(scanner.nextLine().trim());

                System.out.println("Оберіть новий статус:");
                System.out.println("1. В діагностиці | 2. В роботі | 3. Готово | 4. Видано клієнту | 5. Скасовано");
                System.out.print("Ваш вибір (1-5): ");
                String sc = scanner.nextLine().trim();
                String statusStr = switch (sc) {
                    case "1" -> "В діагностиці";
                    case "2" -> "В роботі";
                    case "3" -> "Готово";
                    case "4" -> "Видано клієнту";
                    case "5" -> "Скасовано";
                    default -> "В роботі";
                };

                if (orderDAO.updateStatus(oid, statusStr)) {
                    System.out.println("Статус замовлення #" + oid + " успішно змінено на '" + statusStr + "'");
                } else {
                    System.out.println("Не вдалося оновити статус. Перевірте номер замовлення.");
                }
            }
            case "4" -> {
                System.out.print("Введіть номер замовлення (order_id): ");
                int oid = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Введіть нову вартість ремонту (грн): ");
                BigDecimal newCost = new BigDecimal(scanner.nextLine().trim());

                if (orderDAO.updateCost(oid, newCost)) {
                    System.out.println("Вартість замовлення #" + oid + " оновлено на " + newCost + " грн.");
                } else {
                    System.out.println("Помилка оновлення вартості.");
                }
            }
            case "5" -> {
                System.out.print("Введіть номер замовлення для видалення: ");
                int oid = Integer.parseInt(scanner.nextLine().trim());
                if (orderDAO.delete(oid)) {
                    System.out.println("Замовлення #" + oid + " та всі пов'язані деталі (CASCADE) видалено!");
                } else {
                    System.out.println("Не вдалося видалити замовлення #" + oid);
                }
            }
        }
    }

    private static void handleSparePartsMenu() {
        System.out.println("\n--- [4] МЕНЮ ЗАПЧАСТИН (CRUD) ---");
        System.out.println("1. Переглянути всі запчастини (READ)");
        System.out.println("2. Переглянути запчастини для конкретного замовлення (READ)");
        System.out.println("3. Додати запчастину до замовлення (CREATE / INSERT)");
        System.out.println("4. Видалити запчастину (DELETE)");
        System.out.println("5. Порахувати сумарну вартість запчастин для замовлення (SUM)");
        System.out.println("0. Назад");
        System.out.print("Вибір -> ");

        String op = scanner.nextLine().trim();
        switch (op) {
            case "1" -> sparePartDAO.getAll().forEach(System.out::println);
            case "2" -> {
                System.out.print("Введіть номер замовлення (order_id): ");
                int oid = Integer.parseInt(scanner.nextLine().trim());
                List<SparePart> parts = sparePartDAO.getByOrderId(oid);
                if (parts.isEmpty()) {
                    System.out.println("Для замовлення #" + oid + " запчастин не зафіксовано.");
                } else {
                    System.out.println("Запчастини для замовлення #" + oid + ":");
                    parts.forEach(System.out::println);
                }
            }
            case "3" -> {
                System.out.print("Номер замовлення (order_id): ");
                int oid = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Назва деталі (напр. Акумулятор 4500mAh): ");
                String name = scanner.nextLine().trim();
                System.out.print("Кількість (шт): ");
                int qty = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Ціна за одиницю (грн): ");
                BigDecimal price = new BigDecimal(scanner.nextLine().trim());

                SparePart sp = new SparePart(oid, name, qty, price);
                int genId = sparePartDAO.insert(sp);
                if (genId > 0) {
                    System.out.println("Деталь успішно додано до замовлення #" + oid + " (ID деталі: " + genId + ")");
                } else {
                    System.out.println("Помилка додавання деталі. Перевірте, чи існує замовлення #" + oid);
                }
            }
            case "4" -> {
                System.out.print("Введіть ID запчастини (part_id): ");
                int pid = Integer.parseInt(scanner.nextLine().trim());
                if (sparePartDAO.delete(pid)) {
                    System.out.println("Запчастину #" + pid + " видалено.");
                } else {
                    System.out.println("Помилка видалення запчастини.");
                }
            }
            case "5" -> {
                System.out.print("Введіть номер замовлення (order_id): ");
                int oid = Integer.parseInt(scanner.nextLine().trim());
                BigDecimal total = sparePartDAO.getTotalPartsCostByOrder(oid);
                System.out.println("Загальна сума вартості використаних деталей для #" + oid + ": " + total + " грн.");
            }
        }
    }

    private static void handleTechniciansMenu() {
        System.out.println("\n--- [5] МЕНЮ МАЙСТРІВ (CRUD) ---");
        System.out.println("1. Переглянути всіх майстрів (READ)");
        System.out.println("2. Додати нового майстра (CREATE / INSERT)");
        System.out.println("0. Назад");
        System.out.print("Вибір -> ");

        String op = scanner.nextLine().trim();
        switch (op) {
            case "1" -> technicianDAO.getAll().forEach(System.out::println);
            case "2" -> {
                System.out.print("Ім'я: ");
                String fn = scanner.nextLine().trim();
                System.out.print("Прізвище: ");
                String ln = scanner.nextLine().trim();
                System.out.print("Спеціалізація: ");
                String spec = scanner.nextLine().trim();
                System.out.print("Телефон: ");
                String ph = scanner.nextLine().trim();

                Technician t = new Technician(fn, ln, spec, ph, LocalDate.now());
                int genId = technicianDAO.insert(t);
                if (genId > 0) {
                    System.out.println("Майстра успішно додано з ID: " + genId);
                } else {
                    System.out.println("Помилка додавання майстра (перевірте унікальність телефону).");
                }
            }
        }
    }

    private static void executeJoinQuery() {
        System.out.println("\n========================================================================================================================");
        System.out.println("ЗАВДАННЯ 2.2.1: ЗАПИТ З ОБ'ЄДНАННЯМ ТАБЛИЦЬ (INNER JOIN 4-х ТАБЛИЦЬ: repair_orders, clients, device_types, technicians)");
        System.out.println("========================================================================================================================");

        List<OrderDetailedView> detailedOrders = orderDAO.getDetailedOrders();
        System.out.println("| Номер | Клієнт               | Телефон         | Тип        | Модель             | Майстер              | Статус         | Вартість     |");
        System.out.println("|-------|----------------------|-----------------|------------|--------------------|----------------------|----------------|--------------|");
        for (OrderDetailedView o : detailedOrders) {
            System.out.println(o);
        }
        System.out.println("Всього знайдено записів: " + detailedOrders.size());
    }

    private static void executeFilterQuery() {
        System.out.println("\n--- ЗАВДАННЯ 2.2.2: ЗАПИТ З ФІЛЬТРАЦІЄЮ (WHERE) ---");
        System.out.println("1. Фільтрація замовлень за статусом ремонту (напр. 'В роботі', 'Готово')");
        System.out.println("2. Фільтрація замовлень за мінімальною вартістю (estimated_cost >= X)");
        System.out.print("Вибір (1-2) -> ");

        String fChoice = scanner.nextLine().trim();
        if ("1".equals(fChoice)) {
            System.out.println("Оберіть статус: [1] Прийнято | [2] В діагностиці | [3] В роботі | [4] Готово | [5] Видано клієнту");
            System.out.print("Вибір -> ");
            String sc = scanner.nextLine().trim();
            String status = switch (sc) {
                case "1" -> "Прийнято";
                case "2" -> "В діагностиці";
                case "3" -> "В роботі";
                case "4" -> "Готово";
                case "5" -> "Видано клієнту";
                default -> "В роботі";
            };

            System.out.println("\nРезультати фільтрації WHERE status = '" + status + "':");
            List<OrderDetailedView> list = orderDAO.getOrdersByStatus(status);
            if (list.isEmpty()) {
                System.out.println("Замовлень зі статусом '" + status + "' наразі немає.");
            } else {
                list.forEach(System.out::println);
            }
        } else {
            System.out.print("Введіть мінімальну вартість замовлення (грн): ");
            BigDecimal minVal = new BigDecimal(scanner.nextLine().trim());

            System.out.println("\nРезультати фільтрації WHERE estimated_cost >= " + minVal + ":");
            List<OrderDetailedView> list = orderDAO.getOrdersWithCostAbove(minVal);
            if (list.isEmpty()) {
                System.out.println("Замовлень із вартістю >= " + minVal + " грн не знайдено.");
            } else {
                list.forEach(System.out::println);
            }
        }
    }

    private static void executeAggregateQuery() {
        System.out.println("\n==================================================================================================================");
        System.out.println("ЗАВДАННЯ 2.2.3: ЗАПИТ З АГРЕГАТНИМИ ФУНКЦІЯМИ (GROUP BY, COUNT, SUM, AVG)");
        System.out.println("Статистика результативності та фінансових надходжень у розрізі кожного майстра");
        System.out.println("==================================================================================================================");

        List<TechnicianStats> stats = orderDAO.getTechnicianStatistics();
        System.out.println("| ID     | Майстер              | Спеціалізація                  | Замовлень      | Загальна виручка | Середній чек |");
        System.out.println("|--------|----------------------|--------------------------------|----------------|------------------|--------------|");
        for (TechnicianStats s : stats) {
            System.out.println(s);
        }
        System.out.println("==================================================================================================================");
    }
}
