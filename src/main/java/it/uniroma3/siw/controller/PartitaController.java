package it.uniroma3.siw.controller;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.siw.model.Commento;
import it.uniroma3.siw.model.Partita;
import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.model.VotoMvp;
import it.uniroma3.siw.repository.CommentoRepository;
import it.uniroma3.siw.repository.GiocatoreRepository;
import it.uniroma3.siw.repository.PartitaRepository;
import it.uniroma3.siw.repository.UtenteRepository;
import it.uniroma3.siw.repository.VotoMvpRepository;

@Controller
public class PartitaController {

    @Autowired
    private PartitaRepository partitaRepository;

    @Autowired
    private CommentoRepository commentoRepository;

    @Autowired
    private UtenteRepository utenteRepository; 
    
    @Autowired
    private GiocatoreRepository giocatoreRepository;
    
    @Autowired
    private VotoMvpRepository votoMvpRepository;

    // ==========================================
    // DETTAGLI PARTITA (VISTA PUBBLICA)
    // ==========================================

    @GetMapping("/partita/{id}")
    public String viewPartitaPublic(@PathVariable("id") Long id, Model model, Principal principal) {
        Partita partita = partitaRepository.findById(id).get();
        model.addAttribute("partita", partita);
        model.addAttribute("todosLosJugadores", giocatoreRepository.findAll());
        
        // Verifica stato del voto MVP per l'utente corrente
        boolean yaVoto = false;
        if (principal != null) {
            Utente usuario = utenteRepository.findByUsername(principal.getName()).get();
            yaVoto = votoMvpRepository.existsByPartitaAndUtente(partita, usuario);
        }
        
        model.addAttribute("yaVoto", yaVoto);
        model.addAttribute("rankingMvp", votoMvpRepository.countVotosPorJugador(partita));
        
        return "dettagliPartita";
    }

    // ==========================================
    // COMMENTI
    // ==========================================

    @PostMapping("/partita/{id}/commento")
    public String addCommento(@PathVariable("id") Long id, 
                              @RequestParam("testo") String testo, 
                              Principal principal) {
        
        // Validazione input vuoto
        if (testo == null || testo.trim().isEmpty()) {
            return "redirect:/partita/" + id;
        }

        if (principal != null) {
            Utente autore = utenteRepository.findByUsername(principal.getName()).get();
            Partita partita = partitaRepository.findById(id).get();

            Commento commento = new Commento();
            commento.setTesto(testo); 
            commento.setDataEOra(LocalDateTime.now());
            commento.setAutore(autore);
            commento.setPartita(partita);

            commentoRepository.save(commento);
        }
        return "redirect:/partita/" + id;
    }

    // ==========================================
    // VOTO MVP
    // ==========================================

    @PostMapping("/partita/{id}/votar")
    public String votarMvp(@PathVariable("id") Long id, 
                           @RequestParam("giocatoreId") Long giocatoreId, 
                           Principal principal) {
                           
        if (principal != null) {
        	Utente usuario = utenteRepository.findByUsername(principal.getName()).get();
            Partita partita = partitaRepository.findById(id).get();

            // Controllo per impedire voti multipli
            if (!votoMvpRepository.existsByPartitaAndUtente(partita, usuario)) {
                VotoMvp voto = new VotoMvp();
                voto.setPartita(partita);
                voto.setUtente(usuario);
                voto.setGiocatoreVotado(giocatoreRepository.findById(giocatoreId).get());
                votoMvpRepository.save(voto);
            }
        }
        return "redirect:/partita/" + id;
    }
}