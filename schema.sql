CREATE TABLE IF NOT EXISTS phones (
                                      id SERIAL PRIMARY KEY,
                                      type VARCHAR(50) NOT NULL,
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    price DOUBLE PRECISION NOT NULL,
    year INTEGER NOT NULL,
    storage INTEGER NOT NULL,
    os VARCHAR(100),
    screen_size DOUBLE PRECISION,
    has_buttons BOOLEAN,
    screen_type VARCHAR(100)
    );