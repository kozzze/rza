-- V5__Add_status_column_to_cars.sql

-- Проверка, существует ли уже столбец 'status' в таблице 'cars'
DO $$
BEGIN
    -- Проверяем, существует ли столбец 'status' в таблице 'cars'
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_name = 'cars'
        AND column_name = 'status'
    ) THEN
        -- Если столбца нет, добавляем его с значением по умолчанию 'available'
ALTER TABLE cars
    ADD COLUMN status VARCHAR(255) DEFAULT 'available';
END IF;
END $$;
