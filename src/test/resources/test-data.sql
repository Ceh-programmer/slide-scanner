BEGIN TRANSACTION;

INSERT INTO users (user_id, username, password_hash, role, email_address, phone_number, shipping_address)
VALUES
  (1, 'equite', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'arminius@teutoburg', '555-555-1234', '123 Cherusci Way'),
  (2, 'admin', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'caesar@rubicon', '555-555-5678', '456 Via Sacra'),
  (3, 'Vgoth', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER', 'alaric@moesia.com', '123-456-7890', '789 Danube Delta');

SELECT setval('users_user_id_seq', (SELECT MAX(user_id) FROM users));

INSERT INTO slide_order (user_id, notes, date_received, scan_status, date_scanned, result_url, is_returned)
VALUES
  (1, 'Random notes', '2024-07-01','COMPLETE', '2024-07-14', 'www.aadi.com/fakeuser1', true),
  (2, 'Random notes2', '2025-07-01','SCANNING', '2025-07-14', 'www.aadi.com/fakeuser2', false),
  (3, 'Random notes3', '2025-07-31','RECEIVED', null, null, false);

COMMIT TRANSACTION;
