package it.andrea.affitti.service;

import it.andrea.affitti.model.Contratto;
import it.andrea.affitti.model.Scadenza;
import it.andrea.affitti.repository.ContrattoRepository;
import it.andrea.affitti.repository.ScadenzaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContrattoService {

    private final ContrattoRepository contrattoRepository;
    private final ScadenzaRepository scadenzaRepository;
    private final GeneratoreScadenze generatoreScadenze;

    public ContrattoService(ContrattoRepository contrattoRepository, ScadenzaRepository scadenzaRepository, GeneratoreScadenze generatoreScadenze) {
        this.contrattoRepository = contrattoRepository;
        this.scadenzaRepository = scadenzaRepository;
        this.generatoreScadenze = generatoreScadenze;
    }


    @Transactional
    public Contratto creaContratto(Contratto contratto) {
        Contratto salvato = contrattoRepository.save(contratto);                       // 1. salva il contratto
        List<Scadenza> rate = generatoreScadenze.genera(salvato);                     // 2. genera le rate
        scadenzaRepository.saveAll(rate);                                            // 3. salva tutte le rate
        return salvato;
    }
}