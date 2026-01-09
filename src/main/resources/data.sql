INSERT INTO app_user (id, email, name, surname, password) VALUES --password test1234
    (1, 'test@test.pl', 'Jan', 'Kowalski', '$2a$10$w23uT/fz9gpayv79PgvU0uWzQJ3R/LRs5zVydWuBlosxxGYGqVtli')
    ON DUPLICATE KEY UPDATE
                         email = VALUES(email),
                         name = VALUES(name),
                         surname = VALUES(surname),
                         password = VALUES(password);

-- HOUSES
INSERT INTO house (id, name, user_id) VALUES
(1, 'Dom 1', 1),
(3, 'Dom2', 1)
ON DUPLICATE KEY UPDATE
name = VALUES(name),
user_id = VALUES(user_id);

-- ROOMS
INSERT INTO room (id, house_id, name) VALUES
(6, 1, 'Salon'),
(7, 3, 'Pokój 1')
ON DUPLICATE KEY UPDATE
house_id = VALUES(house_id),
name = VALUES(name);

-- DEVICES
INSERT INTO device (device_type, id, device_name, device_state, brightness, temperature, volume, room_id) VALUES
('LIGHT', 4, 'Lampa', 'OFF', 60, NULL, NULL, 6),
('TV', 5, 'TV', 'OFF', NULL, NULL, 10, 6),
('THERMOSTAT', 6, 'Termo1', 'OFF', NULL, 22, NULL, 7),
('THERMOSTAT', 7, 'Termo2', 'OFF', NULL, 28, NULL, 6)
ON DUPLICATE KEY UPDATE
device_type = VALUES(device_type),
device_name = VALUES(device_name),
device_state = VALUES(device_state),
brightness = VALUES(brightness),
temperature = VALUES(temperature),
volume = VALUES(volume),
room_id = VALUES(room_id);
