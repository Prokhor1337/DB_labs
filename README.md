# Лабораторна робота № 3.3: Додаток із застосуванням ORM, Database-First та міграцій

## Предметна область: Northwind (`northwind`)
- **Студент**: Чертілін Прохор Олексійович, група ТЦР-31
- **Навчальний заклад**: ДУІКТ, Київ – 2026
- **СУБД**: PostgreSQL 17
- **Технологічний стек**: Java 21, Hibernate ORM 6.6 (JPA 3.1), Flyway Migrations 10.20, PostgreSQL JDBC Driver 42.7.4, Maven

## Реалізований функціонал
1. **Database-First (Reverse Engineering)**:
   - Налаштовано `hibernate.reveng.xml` та згенеровано сутності JPA для всіх 8 таблиць БД Northwind (`Category`, `Customer`, `Employee`, `Order`, `OrderDetail`, `Product`, `Shipper`, `Supplier`).
   - Увімкнено валідацію моделі (`hibernate.hbm2ddl.auto = validate`).
2. **Міграції схеми БД (Flyway)**:
   - `V1__Initial_Northwind_Baseline.sql`: базова міграція початкової структури БД Northwind.
   - Зміна моделі: додано поле `notes` (`VARCHAR(255)`) у сутність `Product` (`products`).
   - `V2__Add_Notes_Column_To_Products.sql`: міграція додавання колонки `notes` у таблицю `products`.
3. **Запити 3–6 з Лабораторної роботи № 2 (Варіант 5) через ORM (JPQL / Criteria API)**:
   - **Запит 3**: Мінімальна та максимальна ціна продуктів у кожного постачальника (29 рядків).
   - **Запит 4**: Замовлення, надіслані після потрібної дати, та імена працівників (37 рядків).
   - **Запит 5**: Замовлені продукти із загальною кількістю менше 200 (5 рядків).
   - **Запит 6**: Усі назви продуктів категорії Condiments (12 рядків).
