CREATE DATABASE IF NOT EXISTS tallas_apex;

USE tallas_apex;

CREATE TABLE cliente (
    codigo VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    tipo_cliente VARCHAR(50) NOT NULL,
    direccion VARCHAR(200),
    telefono VARCHAR(30)
);

-- tabla principal de prendas
CREATE TABLE IF NOT EXISTS prenda (
    codigo VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    tipo_prenda VARCHAR(50) NOT NULL,
    tipo_tela VARCHAR(50) NOT NULL,
    caracteristica1 VARCHAR(100),
    caracteristica2 VARCHAR(100),
    codigo_cliente VARCHAR(20),
    FOREIGN KEY (codigo_cliente)
        REFERENCES cliente(codigo)
);

-- tabla con las tallas, precios y stocks
CREATE TABLE IF NOT EXISTS talla_prenda (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_prenda VARCHAR(20) NOT NULL,
    talla VARCHAR(10) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,

    FOREIGN KEY (codigo_prenda)
        REFERENCES prenda(codigo),

    UNIQUE (codigo_prenda, talla)
);

-- estado automatico al registrar
ALTER TABLE prenda
ADD COLUMN estado VARCHAR(20) NOT NULL DEFAULT 'Registrada';


-- insercion de datos
USE tallas_apex;

INSERT INTO cliente
(codigo, nombre, tipo_cliente, direccion, telefono)
VALUES
('CLI-1', 'Colegio San Martin', 'Institucion', 'Av. Central 123', '912345678'),
('CLI-2', 'Club Deportivo Estrella', 'Institucion', 'Calle Norte 456', '923456789'),
('CLI-3', 'Tienda Urbana', 'Empresa', 'Av. Principal 789', '934567890'),
('CLI-4', 'Colegio Los Andes', 'Institucion', 'Pasaje Sur 321', '945678901'),
('CLI-5', 'Club Deportivo Rojo', 'Institucion', 'Calle Uno 654', '956789012'),
('CLI-6', 'Tienda Independiente', 'Empresa', 'Av. Dos 987', '967890123');

INSERT INTO prenda
(codigo, nombre, tipo_prenda, tipo_tela, caracteristica1, caracteristica2, codigo_cliente, estado)
VALUES
('PRE-1', 'Polera Institucional Azul', 'Polera', 'Algodon', 'Corta', 'Redondo', 'CLI-1', 'Activa'),
('PRE-2', 'Poleron Colegio Gris', 'Poleron', 'Algodon', 'Con cierre', 'Con capucha', 'CLI-1', 'Activa'),
('PRE-3', 'Pantalon Deportivo Negro', 'Pantalon', 'Polar', 'Recto', 'Elasticada', 'CLI-2', 'Activa'),
('PRE-4', 'Polera Entrenamiento Blanca', 'Polera', 'Dryfit', 'Corta', 'En V', 'CLI-2', 'Activa'),
('PRE-5', 'Polera Urbana Verde', 'Polera', 'Algodon', 'Corta', 'Redondo', 'CLI-3', 'Activa'),
('PRE-6', 'Pantalon Colegio Azul Marino', 'Pantalon', 'Algodon', 'Recto', 'Normal', 'CLI-4', 'Activa'),
('PRE-7', 'Poleron Institucional Azul', 'Poleron', 'Franela', 'Sin cierre', 'Con capucha', 'CLI-5', 'Activa'),
('PRE-8', 'Polera Club Roja', 'Polera', 'Dryfit', 'Corta', 'Redondo', 'CLI-5', 'Activa'),
('PRE-9', 'Pantalon Independiente Gris', 'Pantalon', 'Algodon', 'Slim', 'Elasticada', 'CLI-6', 'Activa');

INSERT INTO talla_prenda
(codigo_prenda, talla, precio, stock)
VALUES
('PRE-1', 'S', 8990, 15),
('PRE-1', 'M', 8990, 25),
('PRE-1', 'L', 8990, 30),
('PRE-1', 'XL', 8990, 20),
('PRE-1', '2XL', 9990, 10),

('PRE-2', 'S', 18990, 10),
('PRE-2', 'M', 18990, 20),
('PRE-2', 'L', 18990, 20),
('PRE-2', 'XL', 19990, 15),
('PRE-2', '2XL', 19990, 10),

('PRE-3', 'S', 14990, 15),
('PRE-3', 'M', 14990, 20),
('PRE-3', 'L', 14990, 25),
('PRE-3', 'XL', 15990, 20),
('PRE-3', '2XL', 15990, 10),

('PRE-4', 'S', 7990, 20),
('PRE-4', 'M', 7990, 30),
('PRE-4', 'L', 7990, 30),
('PRE-4', 'XL', 8990, 25),
('PRE-4', '2XL', 8990, 15),

('PRE-5', 'S', 9990, 10),
('PRE-5', 'M', 9990, 15),
('PRE-5', 'L', 9990, 20),
('PRE-5', 'XL', 10990, 12),
('PRE-5', '2XL', 10990, 8),

('PRE-6', 'S', 16990, 20),
('PRE-6', 'M', 16990, 25),
('PRE-6', 'L', 16990, 30),
('PRE-6', 'XL', 17990, 20),
('PRE-6', '2XL', 17990, 15),

('PRE-7', 'S', 19990, 10),
('PRE-7', 'M', 19990, 20),
('PRE-7', 'L', 19990, 25),
('PRE-7', 'XL', 20990, 20),
('PRE-7', '2XL', 20990, 10),

('PRE-8', 'S', 8990, 25),
('PRE-8', 'M', 8990, 30),
('PRE-8', 'L', 8990, 35),
('PRE-8', 'XL', 9990, 25),
('PRE-8', '2XL', 9990, 15),

('PRE-9', 'S', 13990, 10),
('PRE-9', 'M', 13990, 15),
('PRE-9', 'L', 13990, 20),
('PRE-9', 'XL', 14990, 15),
('PRE-9', '2XL', 14990, 10);