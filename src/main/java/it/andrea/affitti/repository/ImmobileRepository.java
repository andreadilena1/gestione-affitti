package it.andrea.affitti.repository;

import it.andrea.affitti.model.Immobile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImmobileRepository extends JpaRepository<Immobile, Long> {

}
