package it.uniroma3.siw.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Giocatore;
import it.uniroma3.siw.model.Gol;
import it.uniroma3.siw.model.Partita;
import it.uniroma3.siw.model.Squadra;
import it.uniroma3.siw.repository.GiocatoreRepository;
import it.uniroma3.siw.repository.GolRepository;
import it.uniroma3.siw.repository.PartitaRepository;

@Service
public class PartitaService {

    @Autowired
    private PartitaRepository partitaRepository;
    
    @Autowired
    private GolRepository golRepository;
    
    @Autowired
    private GiocatoreRepository giocatoreRepository;

    // La etiqueta mágica que protege la base de datos
    @Transactional
    public void registrarGol(Long partitaId, Gol gol, Long marcatoreId, Long assistmanId) {
        
        gol.setId(null); // Nuestro truco para que Spring no machaque el gol

        Partita partita = partitaRepository.findById(partitaId).get();
        Giocatore marcatore = giocatoreRepository.findById(marcatoreId).get();
        Squadra squadraGol = marcatore.getSquadra();

        gol.setPartita(partita);
        gol.setSquadra(squadraGol);
        gol.setMarcatore(marcatore);

        if (assistmanId != null) {
            gol.setAssistman(giocatoreRepository.findById(assistmanId).get());
        }

        // LÓGICA DEL MARCADOR
        boolean isHomeTeam = partita.getSquadraHome().getId().equals(squadraGol.getId());
        boolean isPropiaPuerta = "Propia Puerta".equals(gol.getTipoGol());

        if (isPropiaPuerta) {
            if (isHomeTeam) {
                partita.setGoalsAway(partita.getGoalsAway() == null ? 1 : partita.getGoalsAway() + 1);
            } else {
                partita.setGoalsHome(partita.getGoalsHome() == null ? 1 : partita.getGoalsHome() + 1);
            }
        } else {
            if (isHomeTeam) {
                partita.setGoalsHome(partita.getGoalsHome() == null ? 1 : partita.getGoalsHome() + 1);
            } else {
                partita.setGoalsAway(partita.getGoalsAway() == null ? 1 : partita.getGoalsAway() + 1);
            }
        }

        if (partita.getReti() == null) {
            partita.setReti(new java.util.ArrayList<>());
        }
        partita.getReti().add(gol);

        golRepository.save(gol);
        partitaRepository.save(partita);
    }
}