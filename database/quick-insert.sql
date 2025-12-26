INSERT INTO users (email, password, first_name, last_name, phone_number, role, created_at, updated_at) VALUES
('client@test.com', '$2a$10$jM9HV522yJeREL8LSdleYe88Dr.NpdJXhA6nk7/81Pwmdq8n0gVWW', 'Иван', 'Иванов', '+7 (999) 123-45-67', 'CLIENT', NOW(), NOW()),
('owner@test.com', '$2a$10$jM9HV522yJeREL8LSdleYe88Dr.NpdJXhA6nk7/81Pwmdq8n0gVWW', 'Петр', 'Петров', '+7 (999) 234-56-78', 'OWNER', NOW(), NOW()),
('admin@test.com', '$2a$10$jM9HV522yJeREL8LSdleYe88Dr.NpdJXhA6nk7/81Pwmdq8n0gVWW', 'Админ', 'Админов', '+7 (999) 345-67-89', 'ADMIN', NOW(), NOW())
ON CONFLICT (email) DO NOTHING;

INSERT INTO cars (brand, model, year, color, license_plate, daily_price, available, description, owner_id, created_at, updated_at)
SELECT brand, model, year, color, license_plate, daily_price, available, description,
    (SELECT id FROM users WHERE email = 'owner@test.com' LIMIT 1), NOW(), NOW()
FROM (VALUES
    ('Toyota', 'Camry', 2022, 'Белый', 'А123БВ777', 3500.00, true, 'Комфортный седан для городских поездок. Кондиционер, навигация, парктроники.'),
    ('BMW', 'X5', 2023, 'Черный', 'В456ГД777', 8500.00, true, 'Премиальный внедорожник с полным приводом. Кожаный салон, панорамная крыша, все опции.'),
    ('Mercedes-Benz', 'C-Class', 2022, 'Серебристый', 'С789ЕЖ777', 6000.00, true, 'Элегантный седан бизнес-класса. Автоматическая коробка передач, система безопасности.'),
    ('Audi', 'A4', 2023, 'Синий', 'Д012ЗИ777', 5500.00, true, 'Спортивный седан с отличной динамикой. Ксеноновые фары, мультимедиа система.'),
    ('Volkswagen', 'Golf', 2021, 'Красный', 'Е345КЛ777', 3000.00, true, 'Компактный хэтчбек для города. Экономичный расход топлива, надежный двигатель.'),
    ('Hyundai', 'Tucson', 2022, 'Белый', 'Ж678МН777', 4500.00, true, 'Современный кроссовер с просторным салоном. Подходит для семейных поездок.'),
    ('Nissan', 'Qashqai', 2021, 'Серый', 'З901ОП777', 4000.00, false, 'Популярный кроссовер. В настоящее время забронирован.'),
    ('Ford', 'Focus', 2020, 'Черный', 'И234РС777', 2500.00, true, 'Надежный седан для ежедневных поездок. Низкий расход топлива.')
) AS v(brand, model, year, color, license_plate, daily_price, available, description)
ON CONFLICT DO NOTHING;

INSERT INTO bookings (car_id, client_id, start_date, end_date, total_price, status, notes, created_at, updated_at)
SELECT (SELECT id FROM cars WHERE license_plate = car_plate LIMIT 1),
    (SELECT id FROM users WHERE email = 'client@test.com' LIMIT 1),
    start_d, end_d, price, stat, note_text, NOW(), NOW()
FROM (VALUES
    ('З901ОП777', CURRENT_DATE, CURRENT_DATE + INTERVAL '3 days', 12000.00, 'ACTIVE', 'Нужна машина для поездки на дачу'),
    ('А123БВ777', CURRENT_DATE + INTERVAL '5 days', CURRENT_DATE + INTERVAL '7 days', 7000.00, 'CONFIRMED', 'Для деловой поездки'),
    ('В456ГД777', CURRENT_DATE - INTERVAL '10 days', CURRENT_DATE - INTERVAL '7 days', 25500.00, 'COMPLETED', 'Отличная машина, все понравилось'),
    ('С789ЕЖ777', CURRENT_DATE + INTERVAL '10 days', CURRENT_DATE + INTERVAL '12 days', 12000.00, 'PENDING', 'Хочу взять на выходные'),
    ('Д012ЗИ777', CURRENT_DATE + INTERVAL '15 days', CURRENT_DATE + INTERVAL '17 days', 11000.00, 'CANCELLED', 'Планы изменились')
) AS v(car_plate, start_d, end_d, price, stat, note_text);

INSERT INTO reviews (car_id, user_id, rating, comment, created_at, updated_at)
SELECT (SELECT id FROM cars WHERE license_plate = car_plate LIMIT 1),
    (SELECT id FROM users WHERE email = 'client@test.com' LIMIT 1),
    rating_val, comment_text, created_d, created_d
FROM (VALUES
    ('В456ГД777', 5, 'Превосходный автомобиль! Очень комфортный, мощный двигатель. Всем рекомендую.', NOW() - INTERVAL '8 days'),
    ('С789ЕЖ777', 4, 'Хорошая машина, но цена немного завышена. В остальном все отлично.', NOW() - INTERVAL '5 days'),
    ('А123БВ777', 5, 'Отличный выбор для семейных поездок. Просторный салон, комфортная езда.', NOW() - INTERVAL '3 days'),
    ('Д012ЗИ777', 4, 'Неплохая машина, но ожидал большего за такую цену.', NOW() - INTERVAL '2 days'),
    ('Е345КЛ777', 5, 'Отличный вариант для города! Экономичный и маневренный.', NOW() - INTERVAL '1 day')
) AS v(car_plate, rating_val, comment_text, created_d);
