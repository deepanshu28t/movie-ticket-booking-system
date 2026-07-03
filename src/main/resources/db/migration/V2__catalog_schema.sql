CREATE TABLE cities (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL UNIQUE,
                        state VARCHAR(100),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cinemas (
                         id BIGSERIAL PRIMARY KEY,
                         city_id BIGINT NOT NULL REFERENCES cities(id),
                         name VARCHAR(150) NOT NULL,
                         address TEXT,
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE auditoriums (
                             id BIGSERIAL PRIMARY KEY,
                             cinema_id BIGINT NOT NULL REFERENCES cinemas(id),
                             name VARCHAR(50) NOT NULL,
                             total_seats INT NOT NULL,
                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE seats (
                       id BIGSERIAL PRIMARY KEY,
                       auditorium_id BIGINT NOT NULL REFERENCES auditoriums(id),
                       row_label VARCHAR(10) NOT NULL,
                       seat_number INT NOT NULL,
                       seat_type VARCHAR(30) NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       UNIQUE(auditorium_id, row_label, seat_number)
);

CREATE TABLE movies (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255) NOT NULL,
                        language VARCHAR(50),
                        duration_minutes INT NOT NULL,
                        genre VARCHAR(100),
                        release_date DATE,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);