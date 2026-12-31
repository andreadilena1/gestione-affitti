package it.andrea.affitti.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScadenzaTest {

    @Test
    void rataNonPagataEInRitardoDopoIlGiornoDiPagamento() {
        // Arrange
        Immobile immobile = new Immobile("Immobile test", null);
        Unita stanza = new Unita("Stanza 1", TipoUnita.STANZA, immobile);
        Inquilino inquilino = new Inquilino("Mario", "Rossi");
        Contratto contratto = new Contratto(stanza, inquilino,
                LocalDate.of(2026, 10, 1), LocalDate.of(2027, 7, 31),
                new BigDecimal("170.00"), new BigDecimal("60.00"));
        Scadenza rataOttobre = new Scadenza(contratto, LocalDate.of(2026, 10, 1),
                new BigDecimal("170.00"), new BigDecimal("60.00"));

        // Act + Assert
        assertFalse(rataOttobre.isInRitardo(LocalDate.of(2026, 10, 3)));  // il 3: non ancora
        assertFalse(rataOttobre.isInRitardo(LocalDate.of(2026, 10, 5)));  // il 5: ultimo giorno utile
        assertTrue(rataOttobre.isInRitardo(LocalDate.of(2026, 10, 6)));   // il 6: in ritardo
    }

    @Test
    void rataPagataNonEMaiInRitardo() {
        // Arrange: come sopra, poi la rata viene pagata ... (crea contratto e rataOttobre come nel test sopra)
        Immobile immobile = new Immobile("Immobile test", null);
        Unita stanza = new Unita("Stanza 1", TipoUnita.STANZA, immobile);
        Inquilino inquilino = new Inquilino("Mario", "Rossi");
        Contratto contratto = new Contratto(stanza, inquilino, LocalDate.of(2026, 10, 1), LocalDate.of(2027, 7, 31), new BigDecimal("170.00"), new BigDecimal("60.00"));
        Scadenza rataOttobre = new Scadenza(contratto, LocalDate.of(2026, 10, 1), new BigDecimal("170.00"), new BigDecimal("60.00"));

        rataOttobre.setDataPagamento(LocalDate.of(2026, 10, 3));

        // Assert: anche a novembre non è in ritardo, perché è pagata
        assertFalse(rataOttobre.isInRitardo(LocalDate.of(2026, 11, 3)));



    }
}