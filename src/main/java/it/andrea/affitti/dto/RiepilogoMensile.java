package it.andrea.affitti.dto;

import it.andrea.affitti.model.Scadenza;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record RiepilogoMensile(
        LocalDate mese,
        BigDecimal totaleDovuto,
        BigDecimal totaleIncassato,
        List<Scadenza> rateInRitardo
) {}