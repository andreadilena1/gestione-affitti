package it.andrea.affitti.web;

import it.andrea.affitti.model.Immobile;
import it.andrea.affitti.repository.ImmobileRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ImmobileController {
    private final ImmobileRepository immobileRepository;

    public ImmobileController(ImmobileRepository immobileRepository) {
        this.immobileRepository = immobileRepository;
    }

    @GetMapping("/immobili")
    public List<Immobile> getAllImmobili() {
        return immobileRepository.findAll();
    }
}
