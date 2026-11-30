# Сервісний центр: Ремонтна майстерня

Консольний додаток для взаємодії з реляційною базою даних PostgreSQL за архітектурним шаблоном **DAO (Data Access Object)** на базі чистого **JDBC** (аналог ADO.NET для Java, без використання ORM / Hibernate / Spring Data).

## Дисципліна
* **Дисципліна**: Технології проектування та адміністрування баз даних та сховищ даних
* **Лабораторна робота**: № 3.1
* **Варіант**: 15 («Ремонтна майстерня / Сервісний центр»)
* **Студент**: Чертілін Прохор Олексійович, група ТЦР-31, ДУІКТ

---

## Технологічний стек
* **Мова програмування**: Java 21
* **Збірка**: Apache Maven
* **СУБД**: PostgreSQL 17 (БД `repair_workshop_db`)
* **Драйвер БД**: PostgreSQL JDBC Driver (`org.postgresql:postgresql:42.7.4`)
* **Архітектура**: Pure JDBC + DAO pattern (без ORM)

---

## Структура проекту
```
Lab3_RepairWorkshop/
├── pom.xml                                   # Конфігурація Maven
├── run.bat                                   # Запуск додатку
├── build.bat                                 # Компіляція проекту
├── lib/
│   └── postgresql-42.7.4.jar                 # Драйвер PostgreSQL JDBC
└── src/main/java/ua/duikt/workshop/
    ├── Main.java                             # Консольне меню
    ├── util/
    │   └── DatabaseConnection.java           # Фабрика з'єднань з БД
    ├── model/
    │   ├── Client.java                       # Модель клієнта
    │   ├── DeviceType.java                   # Модель типу пристрою
    │   ├── Technician.java                   # Модель майстра
    │   ├── RepairOrder.java                  # Модель замовлення
    │   ├── SparePart.java                    # Модель запчастини
    │   ├── OrderDetailedView.java            # DTO для результатів JOIN
    │   └── TechnicianStats.java              # DTO для результатів GROUP BY
    └── dao/
        ├── ClientDAO.java                    # CRUD операції таблиці clients
        ├── DeviceTypeDAO.java                # Читання та додавання device_types
        ├── TechnicianDAO.java                # CRUD операції таблиці technicians
        ├── SparePartDAO.java                 # CRUD + підрахунок вартості деталей
        └── RepairOrderDAO.java               # CRUD + JOIN (2.2.1) + WHERE (2.2.2) + GROUP BY (2.2.3)
```

---

## Реалізація вимог лабораторної роботи

### 1. CRUD-операції (Завдання 2.1)
* **Create (INSERT)**: додавання клієнтів, замовлень, запчастин та майстрів через параметризовані `PreparedStatement`.
* **Read (SELECT)**: вибірка всіх записів або пошук окремого запису за первинним ключем `id`.
* **Update (UPDATE)**: оновлення контактної інформації клієнтів, зміна статусу та вартості замовлень.
* **Delete (DELETE)**: видалення замовлень (з автоматичним каскадним видаленням деталей завдяки `ON DELETE CASCADE`), клієнтів та деталей.

### 2. Спеціальні запити (Завдання 2.2)
* **2.2.1. Запит з об'єднанням таблиць (INNER JOIN 4-х таблиць)**:  
  З'єднує таблиці `repair_orders`, `clients`, `device_types` та `technicians`, формуючи цілісну картку кожного замовлення.
* **2.2.2. Запит з фільтрацією (WHERE)**:  
  Фільтрація замовлень за статусом ремонту (`status = ?`) або за мінімальною вартістю (`estimated_cost >= ?`).
* **2.2.3. Запит з агрегатними функціями (GROUP BY, COUNT, SUM, AVG)**:  
  Групування замовлень за майстрами з розрахунком кількості робіт, загальної виручки та середнього чека на майстра.

---

## Запуск проекту

### Швидкий запуск на Windows:
Двічі клікніть по файлу `run.bat` або виконайте в терміналі:
```cmd
run.bat
```

### Запуск через Maven:
```cmd
mvn clean compile
mvn exec:java -Dexec.mainClass="ua.duikt.workshop.Main"
```
