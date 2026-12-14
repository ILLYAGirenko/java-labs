CREATE TABLE phones (
    id SERIAL PRIMARY KEY,
    type VARCHAR(20) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    memory INTEGER NOT NULL,
    price DOUBLE PRECISION NOT NULL,
    color VARCHAR(10) NOT NULL,
    year INTEGER NOT NULL,
    os VARCHAR(50),
    button_count INTEGER,
    refresh_rate INTEGER,
    ip_rating VARCHAR(20)
);