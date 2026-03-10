CREATE TABLE libros (
    id                 BIGSERIAL    PRIMARY KEY,
    gutendex_id        INTEGER      NOT NULL UNIQUE,
    titulo             VARCHAR(500) NOT NULL,
    idioma             VARCHAR(10)  NOT NULL,
    numero_descargas   INTEGER      DEFAULT 0,
    autor_id           BIGINT       REFERENCES autores(id)
);