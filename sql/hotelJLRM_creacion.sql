-- Script de creación de la BD hoteljlrm (ejecutar como root)
-- OJO: borra y recrea la BD y el usuario. Solo para desarrollo.

-- 1. Base de datos
DROP SCHEMA IF EXISTS hoteljlrm;

CREATE SCHEMA hoteljlrm
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_es_0900_ai_ci;  -- Español moderno (alternativa tradicional: utf8mb4_spanish2_ci)

USE hoteljlrm;

-- 2. Tabla de clientes (compatible con la clase ClienteJLRM)
CREATE TABLE clientejlrm
(
    idCliente INT          NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(50)  NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email     VARCHAR(100) NOT NULL,
    dni       VARCHAR(9)   NOT NULL,
    clave     VARCHAR(255) NOT NULL,
    PRIMARY KEY (idCliente)
);

-- 3. Usuario de conexión para la aplicación Java (mínimo privilegio)
--    No se borra con el DROP SCHEMA: los usuarios pertenecen al servidor.
DROP USER IF EXISTS 'hoteljlrm_user'@'localhost';

CREATE USER 'hoteljlrm_user'@'localhost'
    IDENTIFIED BY 'master1234';

GRANT SELECT, INSERT, UPDATE, DELETE
    ON hoteljlrm.*
    TO 'hoteljlrm_user'@'localhost';

-- 4. Comprobación
SELECT user, host FROM mysql.user WHERE user = 'hoteljlrm_user';
SHOW GRANTS FOR 'hoteljlrm_user'@'localhost';