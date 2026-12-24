CREATE TABLE scadenza
(
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    contratto_id       BIGINT         NOT NULL REFERENCES contratto (id),
    mese               DATE           NOT NULL,
    importo_canone     NUMERIC(10, 2) NOT NULL,
    importo_condominio NUMERIC(10, 2) NOT NULL,
    data_pagamento     DATE,
    UNIQUE (contratto_id, mese)
);
