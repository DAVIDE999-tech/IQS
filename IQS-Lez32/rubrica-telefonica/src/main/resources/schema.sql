CREATE TABLE IF NOT EXISTS Rubrica_telefonica.Contacts (
    id VARCHAR(36) NOT NULL,
    firstName VARCHAR(50) NOT NULL,
    lastName VARCHAR(100) NOT NULL,
    phone VARCHAR(12) NOT NULL,
    email VARCHAR(200) NULL,
    PRIMARY KEY (id));