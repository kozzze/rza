CREATE TABLE IF NOT EXISTS cars (
                      id SERIAL PRIMARY KEY,
                      brand VARCHAR(255) NOT NULL,
                      country VARCHAR(255) NOT NULL,
                      engine_volume DOUBLE PRECISION NOT NULL,
                      price DOUBLE PRECISION NOT NULL,
                      year INTEGER NOT NULL
);
