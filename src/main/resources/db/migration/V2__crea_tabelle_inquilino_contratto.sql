CREATE TABLE inquilino(
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cognome VARCHAR(100),
    email VARCHAR(150),
    telefono VARCHAR(30)
);

CREATE TABLE contratto(
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    unita_id BIGINT NOT NULL REFERENCES unita(id),
    inquilino_id BIGINT NOT NULL REFERENCES inquilino(id),
    data_inizio DATE NOT NULL,
    data_fine DATE NOT NULL,
    canone_mensile NUMERIC(10,2) NOT NULL,
    quota_condominio NUMERIC(10,2) NOT NULL,
    CHECK (data_fine >= data_inizio)
);
