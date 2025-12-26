# Car Rental Backend

Backend система для аренды автомобилей на Spring Boot 3.

## Технологии

- Java 17
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL
- Swagger/OpenAPI
- Maven

## Быстрый старт

1. Создайте БД: `CREATE DATABASE car_rental_db;`
2. Настройте `application.properties` (username/password)
3. Запустите: `mvn spring-boot:run`
4. Swagger UI: http://localhost:8080/swagger-ui.html

## Тестовые данные

Выполните `database/quick-insert.sql` для добавления тестовых пользователей:
- client@test.com / password123
- owner@test.com / password123
- admin@test.com / password123

## API Endpoints

- `/auth/*` - аутентификация
- `/users/*` - управление профилем
- `/cars/*` - управление автомобилями
- `/bookings/*` - бронирования
- `/cars/{id}/reviews` - отзывы
- `/admin/*` - административные функции

Подробнее в Swagger UI.
