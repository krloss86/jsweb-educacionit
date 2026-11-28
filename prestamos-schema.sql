-- Schema para sistema de préstamos
-- Base de datos: java18

CREATE TABLE IF NOT EXISTS monedas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(50) NOT NULL,
    simbolo VARCHAR(5) NOT NULL
);

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS cuentas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(20) NOT NULL,
    id_moneda INT NOT NULL,
    sucursal VARCHAR(50) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    id_cliente INT NOT NULL,
    FOREIGN KEY (id_moneda) REFERENCES monedas(id),
    FOREIGN KEY (id_cliente) REFERENCES clientes(id)
);

CREATE TABLE IF NOT EXISTS tasas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha_desde DATE NOT NULL,
    fecha_hasta DATE NOT NULL,
    id_moneda INT NOT NULL,
    tasa DECIMAL(10,4) NOT NULL,
    FOREIGN KEY (id_moneda) REFERENCES monedas(id)
);

-- Datos iniciales

INSERT INTO monedas (descripcion, simbolo) VALUES ('Pesos argentinos', '$');
INSERT INTO monedas (descripcion, simbolo) VALUES ('Dólares estadounidenses', 'USD');

INSERT INTO clientes (nombre, apellido) VALUES ('Juan', 'Pérez');
INSERT INTO clientes (nombre, apellido) VALUES ('María', 'García');

INSERT INTO cuentas (numero, id_moneda, sucursal, tipo, id_cliente) VALUES ('0001-0000001', 1, 'Centro', 'CA', 1);
INSERT INTO cuentas (numero, id_moneda, sucursal, tipo, id_cliente) VALUES ('0001-0000002', 2, 'Centro', 'CA', 1);
INSERT INTO cuentas (numero, id_moneda, sucursal, tipo, id_cliente) VALUES ('0002-0000001', 1, 'Norte', 'CC', 2);

INSERT INTO tasas (fecha_desde, fecha_hasta, id_moneda, tasa) VALUES ('2026-01-01', '2026-12-31', 1, 5.5000);
INSERT INTO tasas (fecha_desde, fecha_hasta, id_moneda, tasa) VALUES ('2026-01-01', '2026-12-31', 2, 3.2500);
