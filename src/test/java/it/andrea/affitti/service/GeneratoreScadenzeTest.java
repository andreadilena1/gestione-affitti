package it.andrea.affitti.service;

import it.andrea.affitti.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeneratoreScadenzeTest {

    @Test
    void contrattoDaOttobreALuglioGenera10Rate() {
        // Arrange: prepara i dati
        Immobile immobile = new Immobile("Appartamento test", null);
        Unita primaStanza = new Unita("Stanza 1", TipoUnita.STANZA, immobile);
        Inquilino inquilino1 = new Inquilino("Luigi", "De Giovanni");
        Contratto contratto = new Contratto(primaStanza, inquilino1 ,
                LocalDate.of(2026, 10, 1), LocalDate.of(2027, 7, 31),
                new BigDecimal("170.00"), new BigDecimal("60.00"));

        // Act: esegui il metodo
        GeneratoreScadenze generatore = new GeneratoreScadenze();
        List<Scadenza> rate = generatore.genera(contratto);

        // Assert: verifica il risultato
        assertEquals(10, rate.size());
        assertEquals(LocalDate.of(2026, 10, 1), rate.get(0).getMese());
        assertEquals(LocalDate.of(2027, 7, 1), rate.get(9).getMese());
        assertEquals(new BigDecimal("230.00"), rate.get(0).getTotale());
    }
}