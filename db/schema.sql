CREATE DATABASE IF NOT EXISTS gestion_usuarios
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE gestion_usuarios;

CREATE TABLE IF NOT EXISTS persona (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(10) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL
);

-- Usuario común del proyecto, funciona para XAMPP como para MySQL 8.4
CREATE USER IF NOT EXISTS 'gestion_user'@'localhost' IDENTIFIED BY 'gestion123';
GRANT ALL PRIVILEGES ON gestion_usuarios.* TO 'gestion_user'@'localhost';
FLUSH PRIVILEGES;

INSERT IGNORE INTO persona (cedula, nombre, apellido) VALUES
('1234567890', 'Juan', 'Perez'),
('0987654321', 'Maria', 'Gonzalez'),
('1122334455', 'Pedro', 'Ramirez'),
('1704123452', 'Ana', 'Torres'),
('0915234785', 'Carlos', 'Mendoza'),
('0106345820', 'Lucía', 'Andrade'),
('1721984654', 'Diego', 'Salazar'),
('1307652147', 'Gabriela', 'Vera'),
('1809432170', 'Andrés', 'Castillo'),
('0608123691', 'Sofía', 'Muñoz');