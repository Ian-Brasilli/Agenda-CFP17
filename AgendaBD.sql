-- 1. Crear la base de datos (opcional si ya la tienes)
CREATE DATABASE IF NOT EXISTS agenda_db;
USE agenda_db;

-- 2. Crear la tabla de contactos
CREATE TABLE IF NOT EXISTS contactos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    direccion VARCHAR(150),
    fecha_nacimiento DATE NOT NULL
);

-- 3. Insertar datos de prueba
INSERT INTO contactos (nombre, apellidos, telefono, email, direccion, fecha_nacimiento) VALUES
('Juan', 'García Pérez', '600111222', 'juan.garcia@email.com', 'Calle Mayor 12, Madrid', '1985-05-14'),
('María', 'López Fernández', '611222333', 'maria.lopez@email.com', 'Avenida Diagonal 45, Barcelona', '1990-08-22'),
('Carlos', 'Ruiz Gómez', '622333444', 'carlos.ruiz@email.com', 'Calle Larios 8, Málaga', '1978-12-03'),
('Ana', 'Martínez Sanz', '633444555', 'ana.martinez@email.com', 'Plaza España 1, Sevilla', '1995-02-17'),
('Luis', 'Rodríguez Gil', '644555666', 'luis.rodriguez@email.com', 'Calle Real 33, Valencia', '1982-11-30'),
('Elena', 'Sánchez Torres', '655666777', 'elena.sanchez@email.com', 'Paseo de Gracia 90, Barcelona', '1998-07-09'),
('Javier', 'Pérez Díaz', '666777888', 'javier.perez@email.com', 'Calle Uría 15, Oviedo', '1987-03-25');