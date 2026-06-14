package it.uniroma3.siw.repository;

import org.springframework.data.repository.CrudRepository;

import it.uniroma3.siw.model.Commento;

public interface CommentoRepository extends CrudRepository<Commento, Long> {
    // Si más adelante queremos buscar los comentarios de un partido, lo haremos con esto:
    Iterable<Commento> findByPartitaId(Long partitaId);
}
