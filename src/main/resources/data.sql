-- USERS
INSERT INTO app_user (id, email, name, surname) VALUES
(1, 'test@test.pl', 'Jan', 'Kowalski');

-- HOUSES
INSERT INTO house (id, name, user_id) VALUES
(1, 'Dom 1', 1),
(3, 'Dom2', 1);

-- ROOMS
INSERT INTO room (id, house_id, name) VALUES
(6, 1, 'Salon'),
(7, 3, 'Pokój 1');

-- DEVICES
INSERT INTO device (device_type, id, device_name, device_state, brightness, temperature, volume, room_id) VALUES
('LIGHT', 4, 'Lampa', 'OFF', 60, NULL, NULL, 6),
('TV', 5, 'TV', 'OFF', NULL, NULL, 10, 6),
('THERMOSTAT', 6, 'Termo1', 'OFF', NULL, 22, NULL, 7),
('THERMOSTAT', 7, 'Termo2', 'OFF', NULL, 28, NULL, 6);
