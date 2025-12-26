#!/bin/bash

echo "Создание базы данных car_rental_db..."
psql -U postgres -c "CREATE DATABASE car_rental_db;" 2>/dev/null

if [ $? -eq 0 ]; then
    echo "База данных создана"
else
    echo "База данных уже существует"
fi

echo ""
echo "Проверка подключения..."
psql -U postgres -d car_rental_db -c "SELECT version();"
