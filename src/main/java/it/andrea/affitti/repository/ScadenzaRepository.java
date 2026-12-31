package it.andrea.affitti.repository;


import it.andrea.affitti.model.Scadenza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScadenzaRepository extends JpaRepository<Scadenza, Long> {
    List<Scadenza> findByMese(LocalDate mese);
}
