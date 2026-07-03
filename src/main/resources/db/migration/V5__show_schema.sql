CREATE TABLE shows (
                       id BIGSERIAL PRIMARY KEY,
                       movie_id BIGINT NOT NULL REFERENCES movies(id),
                       auditorium_id BIGINT NOT NULL REFERENCES auditoriums(id),
                       starts_at TIMESTAMP NOT NULL,
                       ends_at TIMESTAMP NOT NULL,
                       base_price_minor BIGINT NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE show_seats (
                            id BIGSERIAL PRIMARY KEY,
                            show_id BIGINT NOT NULL REFERENCES shows(id),
                            seat_id BIGINT NOT NULL REFERENCES seats(id),
                            status VARCHAR(20) NOT NULL,
                            booking_id BIGINT NULL,
                            hold_expires_at TIMESTAMP NULL,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                            UNIQUE(show_id, seat_id)
);