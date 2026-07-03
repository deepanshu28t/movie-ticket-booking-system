INSERT INTO show_seats(show_id, seat_id, status)
SELECT
    1,
    id,
    'AVAILABLE'
FROM seats;