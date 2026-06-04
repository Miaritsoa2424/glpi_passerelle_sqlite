-- Table utilisateur simple
CREATE TABLE IF NOT EXISTS user (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL
);

-- Données de test
INSERT INTO user (name, email) VALUES ('Admin', 'admin@test.com');
INSERT INTO user (name, email) VALUES ('John Doe', 'john@test.com');