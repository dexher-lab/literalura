CREATE TABLE autores (
    id                 BIGSERIAL    PRIMARY KEY,
    nombre             VARCHAR(255) NOT NULL,
    año_nacimiento     INTEGER,
    año_fallecimiento  INTEGER
);