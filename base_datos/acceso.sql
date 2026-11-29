CREATE DATABASE IF NOT EXISTS contapyme_acceso CHARACTER SET utf8mb4;
USE contapyme_acceso;
CREATE TABLE IF NOT EXISTS cuenta (
    usuario VARCHAR(32) PRIMARY KEY,
    clave VARCHAR(160) NOT NULL
);
