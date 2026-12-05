DROP DATABASE IF EXISTS currency_converter_jpa;

CREATE DATABASE currency_converter_jpa
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;


DROP USER IF EXISTS 'currency_app'@'localhost';
CREATE USER 'currency_app'@'localhost' IDENTIFIED BY 'admin123';

GRANT SELECT, INSERT, UPDATE, DELETE ON currency_converter_jpa.* TO 'currency_app'@'localhost';
GRANT CREATE, DROP, ALTER, REFERENCES ON currency_converter_jpa.* TO 'currency_app'@'localhost';
FLUSH PRIVILEGES;
