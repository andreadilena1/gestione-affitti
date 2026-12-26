package it.andrea.affitti.repository;

import it.andrea.affitti.model.Contratto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContrattoRepository extends JpaRepository<Contratto, Long> {

}
