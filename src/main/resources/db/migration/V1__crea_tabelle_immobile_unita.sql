CREATE TABLE immobile(
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    indirizzo VARCHAR(200)
);

CREATE TABLE unita (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome     VARCHAR(50) NOT NULL,
    tipo     VARCHAR(20)  NOT NULL CHECK (tipo IN ('STANZA', 'GARAGE', 'APPARTAMENTO', 'POSTO_AUTO')),
    immobile_id  BIGINT       NOT NULL REFERENCES immobile(id),
    UNIQUE (immobile_id, nome)
);