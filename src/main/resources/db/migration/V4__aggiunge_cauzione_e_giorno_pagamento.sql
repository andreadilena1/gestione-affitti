ALTER TABLE contratto
    ADD COLUMN giorno_pagamento SMALLINT NOT NULL DEFAULT 5 CHECK (giorno_pagamento BETWEEN 1 AND 28),
    ADD COLUMN cauzione_importo NUMERIC(10, 2),
    ADD COLUMN cauzione_data_versamento DATE,
    ADD COLUMN cauzione_stato VARCHAR(20) CHECK ( cauzione_stato IN ('VERSATA', 'TRASFERITA', 'RESTITUITA')),
    ADD COLUMN cauzione_data_restituzione DATE,
    ADD COLUMN cauzione_importo_restituito NUMERIC(10, 2);