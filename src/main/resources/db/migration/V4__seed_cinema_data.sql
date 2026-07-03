INSERT INTO cinemas(city_id, name, address)
VALUES
    (1, 'PVR Koramangala', 'Koramangala, Bangalore');

INSERT INTO auditoriums(cinema_id, name, total_seats)
VALUES
    (1, 'Screen 1', 6);

INSERT INTO seats(auditorium_id, row_label, seat_number, seat_type)
VALUES
    (1, 'A', 1, 'REGULAR'),
    (1, 'A', 2, 'REGULAR'),
    (1, 'A', 3, 'PREMIUM'),
    (1, 'B', 1, 'REGULAR'),
    (1, 'B', 2, 'PREMIUM'),
    (1, 'B', 3, 'RECLINER');