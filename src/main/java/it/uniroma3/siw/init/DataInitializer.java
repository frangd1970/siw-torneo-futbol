package it.uniroma3.siw.init;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import it.uniroma3.siw.model.Giocatore;
import it.uniroma3.siw.model.Squadra;
import it.uniroma3.siw.model.Torneo;
import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.repository.GiocatoreRepository;
import it.uniroma3.siw.repository.SquadraRepository;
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

    @Autowired
    private SquadraRepository squadraRepository;

    @Autowired
    private GiocatoreRepository giocatoreRepository;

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

        // 2. Recuperar los equipos de la base de datos
        // Nota: Asegúrate de que los nombres sean EXACTAMENTE iguales a como los creaste
        Squadra realMadrid = squadraRepository.findByNome("Real Madrid");
        Squadra barcelona = squadraRepository.findByNome("FC Barcelona");

        // 3. Crear los jugadores solo si los equipos existen para evitar errores
        if (realMadrid != null && barcelona != null) {
            
            List<Giocatore> plantillaMadrid = Arrays.asList(
                creaGiocatore("Thibaut", "Courtois", 1, realMadrid),
                creaGiocatore("Dani", "Carvajal", 2, realMadrid),
                creaGiocatore("Éder", "Militão", 3, realMadrid),
                creaGiocatore("David", "Alaba", 4, realMadrid),
                creaGiocatore("Jude", "Bellingham", 5, realMadrid),
                creaGiocatore("Nacho", "Fernández", 6, realMadrid),
                creaGiocatore("Vinícius", "Júnior", 7, realMadrid),
                creaGiocatore("Toni", "Kroos", 8, realMadrid),
                creaGiocatore("Luka", "Modrić", 10, realMadrid),
                creaGiocatore("Rodrygo", "Goes", 11, realMadrid),
                creaGiocatore("Eduardo", "Camavinga", 12, realMadrid),
                creaGiocatore("Federico", "Valverde", 15, realMadrid),
                creaGiocatore("Aurélien", "Tchouaméni", 18, realMadrid),
                creaGiocatore("Antonio", "Rüdiger", 22, realMadrid),
                creaGiocatore("Ferland", "Mendy", 23, realMadrid)
            );
            giocatoreRepository.saveAll(plantillaMadrid);

            List<Giocatore> plantillaBarca = Arrays.asList(
                creaGiocatore("Marc-André", "ter Stegen", 1, barcelona),
                creaGiocatore("João", "Cancelo", 2, barcelona),
                creaGiocatore("Alejandro", "Balde", 3, barcelona),
                creaGiocatore("Ronald", "Araújo", 4, barcelona),
                creaGiocatore("Íñigo", "Martínez", 5, barcelona),
                creaGiocatore("Gavi", "Páez", 6, barcelona),
                creaGiocatore("Ferran", "Torres", 7, barcelona),
                creaGiocatore("Pedri", "González", 8, barcelona),
                creaGiocatore("Robert", "Lewandowski", 9, barcelona),
                creaGiocatore("Raphinha", "Dias", 11, barcelona),
                creaGiocatore("João", "Félix", 14, barcelona),
                creaGiocatore("Andreas", "Christensen", 15, barcelona),
                creaGiocatore("Frenkie", "de Jong", 21, barcelona),
                creaGiocatore("İlkay", "Gündoğan", 22, barcelona),
                creaGiocatore("Jules", "Koundé", 23, barcelona)
            );
            giocatoreRepository.saveAll(plantillaBarca);
            
            System.out.println("✅ Jugadores del Real Madrid y FC Barcelona generados con éxito.");
        } else {
            System.out.println("⚠️ No se generaron jugadores porque no se encontraron los equipos 'Real Madrid' o 'FC Barcelona'.");
        }
    }

    // 4. Método auxiliar para crear jugadores de forma segura
    private Giocatore creaGiocatore(String nome, String cognome, int numero, Squadra squadra) {
        Giocatore g = new Giocatore();
        g.setNome(nome);
        g.setCognome(cognome);
        g.setNumeroMaglia(numero);
        g.setSquadra(squadra);
        return g;
    }
}