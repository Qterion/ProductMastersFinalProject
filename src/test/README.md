# Тестирование

## Запуск тестов

```bash
mvn test
```

## Структура тестов

- `repository/` - тесты репозиториев (DataJpaTest)
- `service/` - тесты сервисов (SpringBootTest с Testcontainers)
- `controller/` - тесты контроллеров (MockMvc с Testcontainers)
- `integration/` - базовый класс для интеграционных тестов

## Testcontainers

Тесты используют PostgreSQL контейнер через Testcontainers. Контейнер запускается автоматически при выполнении тестов.

## Профиль тестирования

Используется профиль `test` с настройками из `application-test.properties`.

