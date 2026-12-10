-- =====================================================================
-- MemoriaAustral1880 - Base de datos (MySQL 8)
-- Crea la base de datos memoria_austral_1880, sus tablas y datos iniciales.
-- Patrón de tabla única (Single Table Inheritance).
-- =====================================================================

DROP DATABASE IF EXISTS memoria_austral_1880;
CREATE DATABASE memoria_austral_1880 CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE memoria_austral_1880;

-- Catálogo de tipos de expediente
CREATE TABLE tipo_expediente (
                                 id_tipo      INT          NOT NULL,
                                 codigo_tipo  VARCHAR(30)  NOT NULL,
                                 descripcion  VARCHAR(60)  NOT NULL,
                                 CONSTRAINT pk_tipo_expediente PRIMARY KEY (id_tipo),
                                 CONSTRAINT uq_tipo_expediente_codigo UNIQUE (codigo_tipo)
);

-- Expedientes históricos registrados.
-- Las columnas específicas quedan en NULL cuando no corresponden al tipo del expediente.
CREATE TABLE expediente_memoria (
                                    id                      INT            NOT NULL AUTO_INCREMENT,
                                    id_tipo                 INT            NOT NULL,
                                    codigo_bitacora         VARCHAR(40)    NOT NULL,
                                    territorio              VARCHAR(80)    NOT NULL,
                                    comunidad_familia       VARCHAR(120)   NOT NULL,
                                    anio_registro           INT            NOT NULL,
                                    distancia_km            DOUBLE         NOT NULL,
                                    estado                  VARCHAR(30)    NOT NULL,
                                    costo_estimado          DOUBLE         NOT NULL,
                                    rut_historiador         VARCHAR(20)    NOT NULL,
                                    nombre_historiador      VARCHAR(100)   NOT NULL,
                                    especialidad_historiador VARCHAR(80)   NOT NULL,

    -- Atributos específicos (ajustables según cada subclase)
                                    campo_especifico_1      VARCHAR(120)   NULL,
                                    campo_especifico_2      VARCHAR(120)   NULL,
                                    gravedad_impacto        VARCHAR(30)    NULL,
                                    lengua_originaria       VARCHAR(40)    NULL,

                                    CONSTRAINT pk_expediente_memoria PRIMARY KEY (id),
                                    CONSTRAINT uq_expediente_codigo_bitacora UNIQUE (codigo_bitacora),
                                    CONSTRAINT fk_expediente_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_expediente (id_tipo),
                                    CONSTRAINT ck_expediente_anio CHECK (anio_registro BETWEEN 1500 AND 2100),
                                    CONSTRAINT ck_expediente_distancia CHECK (distancia_km >= 0),
                                    CONSTRAINT ck_expediente_costo CHECK (costo_estimado >= 0)
);

-- Datos iniciales del catálogo
INSERT INTO tipo_expediente (id_tipo, codigo_tipo, descripcion) VALUES
                                                                    (1, 'DESPOJO_TERRITORIAL', 'Despojo Territorial'),
                                                                    (2, 'TESTIMONIO_SUPERVIVENCIA', 'Testimonio Supervivencia'),
                                                                    (3, 'GOLETA_MISION', 'Goleta Misión');