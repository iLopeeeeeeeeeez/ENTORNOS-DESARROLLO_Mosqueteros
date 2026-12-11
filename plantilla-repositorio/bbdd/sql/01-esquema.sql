-- =============================================================
-- 01-esquema.sql · Creación de las tablas
-- Proyecto: RETO · ROCKTHESPORT
-- SGBD: MySQL 8
-- Ejecución: mysql -u root -p rockthesport < bbdd/sql/01-esquema.sql
-- =============================================================

CREATE DATABASE IF NOT EXISTS rockthesport
CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE rockthesport;

CREATE TABLE ciudad (
    IdCiudad INT NOT NULL AUTO_INCREMENT,
    NomCiudad VARCHAR(100) NOT NULL,
    UbGeo VARCHAR(255) NOT NULL,
    PRIMARY KEY (IdCiudad),
    UNIQUE KEY (NomCiudad)
);

CREATE TABLE evento_deportivo (
    IdEventoDep INT NOT NULL AUTO_INCREMENT,
    Nombre VARCHAR(100) NOT NULL,
    Deporte VARCHAR(60) NOT NULL,
    IdCiudad INT NOT NULL,
    PRIMARY KEY (IdEventoDep),
    CONSTRAINT fk_evento_ciudad
        FOREIGN KEY (IdCiudad)
        REFERENCES ciudad (IdCiudad)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE edicion (
    IdEdicion INT NOT NULL AUTO_INCREMENT,
    Fecha DATE NOT NULL,
    IdEventoDep INT NOT NULL,
    PRIMARY KEY (IdEdicion),
    CONSTRAINT fk_edicion_evento
        FOREIGN KEY (IdEventoDep)
        REFERENCES evento_deportivo (IdEventoDep)
);

CREATE TABLE inscripcion (
    IdInscripcion INT NOT NULL AUTO_INCREMENT,
    Estado ENUM('Pendiente', 'Confirmada', 'Rechazada', 'Cancelada')
        NOT NULL DEFAULT 'Pendiente',
    NDorsal INT NOT NULL,
    IDEdicion INT NOT NULL,
    PRIMARY KEY (IdInscripcion),
    UNIQUE KEY (NDorsal),
    CONSTRAINT fk_inscripcion_edicion
        FOREIGN KEY (IDEdicion)
        REFERENCES edicion (IdEdicion),
    CONSTRAINT CHK_DORSAL CHECK (NDorsal > 0)
);

CREATE TABLE deportistas (
    DNI VARCHAR(9) NOT NULL,
    Nombre VARCHAR(100) NOT NULL,
    Edad INT NOT NULL,
    Genero VARCHAR(20) NOT NULL,
    Telefono VARCHAR(15) DEFAULT NULL,
    IdInscripcion INT NOT NULL,
    PRIMARY KEY (DNI),
    CONSTRAINT fk_deportistas_inscripcion
        FOREIGN KEY (IdInscripcion)
        REFERENCES inscripcion (IdInscripcion),
    CONSTRAINT CHK_Edad CHECK (Edad BETWEEN 0 AND 100)
);

CREATE TABLE tiempo_rendimiento (
    IdTiempoRend INT NOT NULL AUTO_INCREMENT,
    Tiempo TIME NOT NULL,
    FechaRegis DATE NOT NULL DEFAULT (CURDATE()),
    Posicion INT NOT NULL,
    IdInscripcion INT NOT NULL,
    PRIMARY KEY (IdTiempoRend),
    UNIQUE KEY (Posicion),
    UNIQUE KEY (IdInscripcion),
    CONSTRAINT fk_tiempo_inscripcion
        FOREIGN KEY (IdInscripcion)
        REFERENCES inscripcion (IdInscripcion),
    CONSTRAINT CHK_Posicion CHECK (Posicion > 0),
    CONSTRAINT CHK_Tiempo CHECK (Tiempo >= '00:00:00')
);

