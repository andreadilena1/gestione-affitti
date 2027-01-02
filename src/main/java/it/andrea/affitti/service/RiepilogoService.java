package it.andrea.affitti.service;

import it.andrea.affitti.dto.RiepilogoMensile;
import it.andrea.affitti.model.Scadenza;
import it.andrea.affitti.repository.ScadenzaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiepilogoService {

    private final ScadenzaRepository scadenzaRepository;

    public RiepilogoService(ScadenzaRepository scadenzaRepository) {
        this.scadenzaRepository = scadenzaRepository;
    }

    @Transactional(readOnly = true)
    public RiepilogoMensile calcola(YearMonth mese, LocalDate oggi) {
        List<Scadenza> rate = scadenzaRepository.findByMese(mese.atDay(1));

        BigDecimal totaleDovuto = BigDecimal.ZERO;
        BigDecimal totaleIncassato = BigDecimal.ZERO;
        List<Scadenza> rateInRitardo = new ArrayList<>();

        for (Scadenza rata : rate) {
            totaleDovuto = totaleDovuto.add(rata.getTotale());
            if (rata.isPagata()) {
                totaleIncassato = totaleIncassato.add(rata.getTotale());
            }
            if (rata.isInRitardo(oggi)) {
                rateInRitardo.add(rata);
            }
        }

        return new RiepilogoMensile(mese.atDay(1), totaleDovuto, totaleIncassato, rateInRitardo);
    }
}