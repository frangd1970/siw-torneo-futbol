package it.uniroma3.siw.init;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import it.uniroma3.siw.model.Torneo;
import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.repository.TorneoRepository;
import it.uniroma3.siw.repository.UtenteRepository;
import it.uniroma3.siw.service.UtenteService;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TorneoRepository torneoRepository;
    
    @Autowired
    private UtenteService utenteService;
    
    @Autowired
    private UtenteRepository utenteRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Creare un ADMIN di default se non esiste
        if (utenteRepository.findByUsername("admin").isEmpty()) {
            Utente admin = new Utente();
            admin.setUsername("admin");
            admin.setPassword("admin"); 
            // UtenteService si occupa di criptare la password prima del salvataggio
            utenteService.registerUser(admin, "ADMIN");
            System.out.println("✅ Utente ADMIN creato (user: admin / pass: admin)");
        }

        // 2. Creare Tornei di prova se il database è vuoto
        if (torneoRepository.count() == 0) {
            Torneo t1 = new Torneo();
            t1.setNome("Champions League Roma Tre");
            t1.setAnno(2026);
            t1.setDescrizione("Torneo ufficiale di Ingegneria Informatica.");
            torneoRepository.save(t1);

            Torneo t2 = new Torneo();
            t2.setNome("Campionato Primavera");
            t2.setAnno(2026);
            t2.setDescrizione("Fase a gironi iniziale.");
            torneoRepository.save(t2);
            
            System.out.println("✅ Tornei di prova caricati con successo");
        }
    }
}