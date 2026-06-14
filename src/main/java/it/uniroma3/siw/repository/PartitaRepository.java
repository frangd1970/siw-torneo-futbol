package it.uniroma3.siw.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import it.uniroma3.siw.model.Partita;
import it.uniroma3.siw.model.Torneo;

public interface PartitaRepository extends CrudRepository<Partita, Long> {
    
    // Nueva herramienta para buscar partidos por torneo
    List<Partita> findByTorneo(Torneo torneo);
}