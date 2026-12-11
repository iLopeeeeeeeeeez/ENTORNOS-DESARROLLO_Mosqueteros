-- =============================================================
-- 02-datos-prueba.sql · Datos de prueba
-- Ejecutar DESPUÉS de 01-esquema.sql
-- Ejecución: mysql -u root -p <nombre_bd> < bbdd/sql/02-datos-prueba.sql
-- =============================================================

USE rockthesport;

-- =============================================================
-- CIUDAD
-- =============================================================

INSERT INTO ciudad (NomCiudad, UbGeo) VALUES
('Madrid', '40.4168,-3.7038'),
('Barcelona', '41.3874,2.1686'),
('Valencia', '39.4699,-0.3763'),
('Sevilla', '37.3891,-5.9845'),
('Bilbao', '43.2630,-2.9350'),
('Málaga', '36.7213,-4.4214'),
('Zaragoza', '41.6488,-0.8891'),
('Granada', '37.1773,-3.5986'),
('Alicante', '38.3452,-0.4810'),
('San Sebastián', '43.3183,-1.9812');


-- =============================================================
-- EVENTO_DEPORTIVO
-- =============================================================

INSERT INTO evento_deportivo (Nombre, Deporte, IdCiudad) VALUES
('Maratón de Madrid', 'Atletismo', 1),
('Carrera de Barcelona', 'Atletismo', 2),
('Triatlón de Valencia', 'Triatlón', 3),
('Media Maratón de Sevilla', 'Atletismo', 4),
('Carrera Popular de Bilbao', 'Atletismo', 5),
('Ciclismo Costa del Sol', 'Ciclismo', 6),
('Maratón de Zaragoza', 'Atletismo', 7),
('Trail Sierra Nevada', 'Trail', 8),
('Triatlón de Alicante', 'Triatlón', 9),
('Carrera de San Sebastián', 'Atletismo', 10);


-- =============================================================
-- EDICION
-- =============================================================

INSERT INTO edicion (Fecha, IdEventoDep) VALUES
('2026-01-15', 1),
('2026-02-20', 2),
('2026-03-10', 3),
('2026-04-05', 4),
('2026-05-12', 5),
('2026-06-18', 6),
('2026-07-22', 7),
('2026-08-14', 8),
('2026-09-09', 9),
('2026-10-25', 10);


-- =============================================================
-- INSCRIPCION
-- =============================================================

INSERT INTO inscripcion (Estado, NDorsal, IDEdicion) VALUES
('Confirmada', 101, 1),
('Confirmada', 102, 2),
('Pendiente', 103, 3),
('Confirmada', 104, 4),
('Rechazada', 105, 5),
('Confirmada', 106, 6),
('Cancelada', 107, 7),
('Confirmada', 108, 8),
('Pendiente', 109, 9),
('Confirmada', 110, 10);


-- =============================================================
-- DEPORTISTAS
-- =============================================================

INSERT INTO deportistas (DNI, Nombre, Edad, Genero, Telefono, IdInscripcion) VALUES
('12345678A', 'Carlos García', 25, 'Masculino', '600123456', 1),
('23456789B', 'Laura Martínez', 22, 'Femenino', '611234567', 2),
('34567890C', 'Javier López', 30, 'Masculino', '622345678', 3),
('45678901D', 'Ana Sánchez', 27, 'Femenino', '633456789', 4),
('56789012E', 'David Fernández', 35, 'Masculino', '644567890', 5),
('67890123F', 'Marta Ruiz', 24, 'Femenino', '655678901', 6),
('78901234G', 'Pablo Gómez', 29, 'Masculino', '666789012', 7),
('89012345H', 'Lucía Pérez', 21, 'Femenino', '677890123', 8),
('90123456J', 'Sergio Díaz', 32, 'Masculino', '688901234', 9),
('01234567K', 'Elena Romero', 26, 'Femenino', '699012345', 10);


-- =============================================================
-- TIEMPO_RENDIMIENTO
-- =============================================================

INSERT INTO tiempo_rendimiento (Tiempo, FechaRegis, Posicion, IdInscripcion) VALUES
('02:45:30', '2026-01-16', 1, 1),
('03:12:45', '2026-02-21', 2, 2),
('01:35:20', '2026-03-11', 3, 3),
('01:48:15', '2026-04-06', 4, 4),
('02:05:40', '2026-05-13', 5, 5),
('02:20:10', '2026-06-19', 6, 6),
('03:01:25', '2026-07-23', 7, 7),
('04:15:50', '2026-08-15', 8, 8),
('01:42:35', '2026-09-10', 9, 9),
('02:55:00', '2026-10-26', 10, 10);

