DROP DATABASE IF EXISTS currency_converter;

CREATE DATABASE currency_converter
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE currency_converter;

CREATE TABLE Currency (
    abbreviation CHAR(3) NOT NULL,
    name VARCHAR(50) NOT NULL,
    rate DECIMAL(18, 6) NOT NULL,
    PRIMARY KEY (abbreviation)
);

INSERT INTO Currency (abbreviation, name, rate) VALUES
    ('EUR', 'Euro', 1.000000),
    ('USD', 'US Dollar', 1.095700),
    ('GBP', 'British Pound', 0.835040),
    ('JPY', 'Japanese Yen', 174.810000),
    ('CHF', 'Swiss Franc', 0.915700),
    ('CAD', 'Canadian Dollar', 1.560800),
    ('SEK', 'Swedish Krona', 11.208000),
    ('NOK', 'Norwegian Krone', 10.685000),
    ('AUD', 'Australian Dollar', 1.643100);

DROP USER IF EXISTS 'root'@'localhost';

CREATE USER 'root'@'localhost'
    IDENTIFIED BY 'admin123';

GRANT SELECT, INSERT ON currency_converter.* TO 'root'@'localhost';
