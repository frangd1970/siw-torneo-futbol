package it.uniroma3.siw.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import it.uniroma3.siw.model.Partita;
import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.model.VotoMvp;

public interface VotoMvpRepository extends CrudRepository<VotoMvp, Long> {
    
    boolean existsByPartitaAndUtente(Partita partita, Utente utente);

    // NUEVO: Obtener la lista de jugadores votados y cuántos votos tienen
    @Query("SELECT v.giocatoreVotado, COUNT(v) FROM VotoMvp v WHERE v.partita = :partita GROUP BY v.giocatoreVotado ORDER BY COUNT(v) DESC")
    List<Object[]> countVotosPorJugador(@Param("partita") Partita partita);
}
