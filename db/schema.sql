-- DDL + seed data para el vertical slice "Validar Ingreso a Socios"
-- SQL Server 2014

-- ---------------------------------------------------------------
-- TABLAS
-- ---------------------------------------------------------------

CREATE TABLE Socio (
    id               INT          IDENTITY(1,1) PRIMARY KEY,
    nombre           VARCHAR(100) NOT NULL,
    apellido         VARCHAR(100) NOT NULL,
    dni              VARCHAR(20)  NOT NULL UNIQUE,
    telefono         VARCHAR(20),
    domicilio        VARCHAR(200),
    email            VARCHAR(100),
    fecha_nacimiento DATE,
    obra_social      VARCHAR(100),
    estado           VARCHAR(20)  NOT NULL DEFAULT 'ACTIVO'
);

CREATE TABLE TarjetaRFID (
    id_tarjeta INT          IDENTITY(1,1) PRIMARY KEY,
    uid        VARCHAR(50)  NOT NULL UNIQUE,
    id_socio   INT          NOT NULL REFERENCES Socio(id),
    estado     VARCHAR(20)  NOT NULL DEFAULT 'ACTIVA'
);

CREATE TABLE CertificadoMedico (
    id                INT  IDENTITY(1,1) PRIMARY KEY,
    id_socio          INT  NOT NULL REFERENCES Socio(id),
    fecha_emision     DATE NOT NULL,
    fecha_vencimiento DATE NOT NULL
);

CREATE TABLE Ingreso (
    id       INT  IDENTITY(1,1) PRIMARY KEY,
    id_socio INT  NOT NULL REFERENCES Socio(id),
    fecha    DATE NOT NULL,
    hora     TIME NOT NULL
);

-- ---------------------------------------------------------------
-- SEED DATA — tres ramas de la demo
-- ---------------------------------------------------------------

-- Socio ACTIVO con certificado vigente
INSERT INTO Socio (nombre, apellido, dni, estado)
VALUES ('Maria', 'Gomez', '28111111', 'ACTIVO');

-- Socio MOROSO con certificado vencido
INSERT INTO Socio (nombre, apellido, dni, estado)
VALUES ('Carlos', 'Lopez', '32222222', 'MOROSO');

-- Socio SUSPENDIDO sin certificado
INSERT INTO Socio (nombre, apellido, dni, estado)
VALUES ('Ana', 'Perez', '40333333', 'SUSPENDIDO');

-- Tarjetas vinculadas
INSERT INTO TarjetaRFID (uid, id_socio, estado) VALUES ('RFID-ACTIVO-001', 1, 'ACTIVA');
INSERT INTO TarjetaRFID (uid, id_socio, estado) VALUES ('RFID-MOROSO-002', 2, 'ACTIVA');
INSERT INTO TarjetaRFID (uid, id_socio, estado) VALUES ('RFID-SUSPND-003', 3, 'ACTIVA');

-- Certificados médicos
-- Maria: vigente (vence 2027-06-30)
INSERT INTO CertificadoMedico (id_socio, fecha_emision, fecha_vencimiento)
VALUES (1, '2026-01-10', '2027-06-30');

-- Carlos: vencido (venció 2025-12-31)
INSERT INTO CertificadoMedico (id_socio, fecha_emision, fecha_vencimiento)
VALUES (2, '2025-01-05', '2025-12-31');

-- Ana: sin certificado (no se inserta fila)
