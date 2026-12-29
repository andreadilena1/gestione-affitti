package it.andrea.affitti.service;

import it.andrea.affitti.model.*;
import it.andrea.affitti.repository.ImmobileRepository;
import it.andrea.affitti.repository.InquilinoRepository;
import it.andrea.affitti.repository.ScadenzaRepository;
import it.andrea.affitti.repository.UnitaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
class ContrattoServiceTest {

    @Autowired
    private ContrattoService contrattoService;
    @Autowired private ImmobileRepository immobileRepository;
    @Autowired private UnitaRepository unitaRepository;
    @Autowired private InquilinoRepository inquilinoRepository;
    @Autowired private ScadenzaRepository scadenzaRepository;

    @Test
    void creaContrattoSalvaAncheLe10Rate() {
        // Arrange: salva nel database immobile, stanza e inquilino
        Immobile immobile = immobileRepository.save(new Immobile("Immobile test", null));
        Unita stanza = unitaRepository.save(new Unita("Stanza 3", TipoUnita.STANZA, immobile));
        Inquilino inquilino = inquilinoRepository.save(new Inquilino("Antonella", "Nella"));
        Contratto contratto = new Contratto(stanza, inquilino,
                LocalDate.of(2026, 10, 1), LocalDate.of(2027, 7, 31),
                new BigDecimal("170.00"), new BigDecimal("60.00"));
        long rateIniziali = scadenzaRepository.count();

        // Act
        Contratto salvato = contrattoService.creaContratto(contratto);

        // Assert
        assertNotNull(salvato.getId());
        assertEquals(rateIniziali + 10, scadenzaRepository.count());
    }
}