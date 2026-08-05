-- ============================================================
-- CR QBR Tracker - Application Users
-- Default password for all users: admin123
-- ============================================================

DELETE FROM CR_USERS;

INSERT INTO CR_USERS (USERNAME, PASSWORD, ROLE) VALUES (
    'admin',
    '$2b$10$kUgm4sPY3aajixV9D7aaKebt6RfNa5iZSlFLvE1aUIpFAeGPjRIVy',
    'ADMIN'
);

INSERT INTO CR_USERS (USERNAME, PASSWORD, ROLE) VALUES (
    'viewer',
    '$2b$10$kUgm4sPY3aajixV9D7aaKebt6RfNa5iZSlFLvE1aUIpFAeGPjRIVy',
    'USER'
);

COMMIT;
