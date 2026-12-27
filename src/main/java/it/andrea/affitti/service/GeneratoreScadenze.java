package it.andrea.affitti.service;

import it.andrea.affitti.model.Contratto;
import it.andrea.affitti.model.Scadenza;
import org.springframework.stereotype.Component;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Component
public class GeneratoreScadenze {
    public List<Scadenza> genera(Contratto contratto) {
        List<Scadenza> listaScadenze = new ArrayList<>();
        YearMonth primoMese = YearMonth.from(contratto.getDataInizio());
        YearMonth ultimoMese = YearMonth.from(contratto.getDataFine());

        YearMonth corrente = primoMese;

        while (!corrente.isAfter(ultimoMese)) {
            Scadenza scadenza = new Scadenza(contratto, corrente.atDay(1), contratto.getCanoneMensile(), contratto.getQuotaCondominio());
            listaScadenze.add(scadenza);
            corrente = corrente.plusMonths(1);
        }
        return listaScadenze;
    }
}
