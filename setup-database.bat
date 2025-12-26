@echo off
echo Создание базы данных car_rental_db...
psql -U postgres -c "CREATE DATABASE car_rental_db;" 2>nul

if %errorlevel% equ 0 (
    echo База данных создана
) else (
    echo База данных уже существует
)

echo.
echo Проверка подключения...
psql -U postgres -d car_rental_db -c "SELECT version();"

pause
