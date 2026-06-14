package it.uniroma3.siw.controller;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import it.uniroma3.siw.model.Arbitro;
import it.uniroma3.siw.model.Giocatore;
import it.uniroma3.siw.model.Gol;
import it.uniroma3.siw.model.Partita;
import it.uniroma3.siw.model.Squadra;
import it.uniroma3.siw.model.Torneo;
import it.uniroma3.siw.repository.ArbitroRepository;
import it.uniroma3.siw.repository.GiocatoreRepository;
import it.uniroma3.siw.repository.PartitaRepository;
import it.uniroma3.siw.repository.SquadraRepository;
import it.uniroma3.siw.repository.TorneoRepository;
import it.uniroma3.siw.service.PartitaService;
import jakarta.validation.Valid;

@Controller
public class AdminController {

    @Autowired
    private SquadraRepository squadraRepository;

    @Autowired
    private TorneoRepository torneoRepository;
    
    @Autowired
    private ArbitroRepository arbitroRepository;
    
    @Autowired
    private PartitaRepository partitaRepository;

    @Autowired
    private GiocatoreRepository giocatoreRepository; 
    
    @Autowired
    private PartitaService partitaService;

    // ==========================================
    // DASHBOARD
    // ==========================================

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("tornei", torneoRepository.findAll());
        model.addAttribute("giocatori", giocatoreRepository.findAll());
        model.addAttribute("squadre", squadraRepository.findAll());
        model.addAttribute("arbitri", arbitroRepository.findAll());
        model.addAttribute("partite", partitaRepository.findAll());
        return "admin/dashboard";
    }

    // ==========================================
    // TORNEI
    // ==========================================

    @GetMapping("/admin/torneo/add")
    public String formNuovoTorneo(Model model) {
        model.addAttribute("torneo", new Torneo());
        return "admin/formTorneo";
    }

    @PostMapping("/admin/torneo")
    public String saveTorneo(@Valid @ModelAttribute("torneo") Torneo torneo, 
                             BindingResult bindingResult) {
        
        if (bindingResult.hasErrors()) {
            return "admin/formTorneo"; 
        }
        torneoRepository.save(torneo);
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/admin/torneo/delete/{id}")
    public String deleteTorneo(@PathVariable("id") Long id) {
        torneoRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    // ==========================================
    // SQUADRE
    // ==========================================

    @GetMapping("/admin/squadra/add")
    public String formNuovaSquadra(Model model) {
        model.addAttribute("squadra", new Squadra());
        model.addAttribute("tornei", torneoRepository.findAll());
        return "admin/formSquadra";
    }

    @GetMapping("/admin/squadra/edit/{id}")
    public String editSquadra(@PathVariable("id") Long id, Model model) {
        Squadra squadra = squadraRepository.findById(id).get();
        model.addAttribute("squadra", squadra);
        model.addAttribute("tornei", torneoRepository.findAll()); 
        return "admin/formSquadra";
    }

    @PostMapping("/admin/squadra")
    public String salvaSquadra(@Valid @ModelAttribute("squadra") Squadra squadra, 
                               BindingResult bindingResult,
                               @RequestParam(value = "fileImage", required = false) MultipartFile fileImage) {
        
        if (bindingResult.hasErrors()) {
            return "admin/formSquadra";
        }

        // Gestione upload logo
        if (fileImage != null && !fileImage.isEmpty()) {
            try {
                String fileName = fileImage.getOriginalFilename();
                squadra.setLogo(fileName);
                
                String uploadDir = "src/main/resources/static/uploads/";
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                
                try (InputStream inputStream = fileImage.getInputStream()) {
                    Path filePath = uploadPath.resolve(fileName);
                    Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (Exception e) {
                // Log exception in a real scenario
            }
        }

        squadraRepository.save(squadra);
        return "redirect:/admin/dashboard?success=true";
    }

    @GetMapping("/admin/squadra/delete/{id}")
    public String deleteSquadra(@PathVariable("id") Long id) {
        Squadra squadra = squadraRepository.findById(id).get();
        
        // Eliminazione in cascata logica
        for (Partita p : partitaRepository.findAll()) {
            if (p.getSquadraHome().getId().equals(id) || p.getSquadraAway().getId().equals(id)) {
                partitaRepository.delete(p);
            }
        }
        
        for (Torneo t : squadra.getTornei()) {
            t.getSquadre().remove(squadra);
            torneoRepository.save(t);
        }

        for (Giocatore g : squadra.getGiocatori()) {
            g.setSquadra(null);
            giocatoreRepository.save(g);
        }
        
        squadraRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    // ==========================================
    // GIOCATORI
    // ==========================================

    @GetMapping("/admin/giocatore/add")
    public String formNuovoGiocatore(Model model) {
        model.addAttribute("giocatore", new Giocatore());
        model.addAttribute("squadre", squadraRepository.findAll()); 
        return "admin/formGiocatore"; 
    }

    @GetMapping("/admin/giocatore/edit/{id}")
    public String editGiocatore(@PathVariable("id") Long id, Model model) {
        Giocatore giocatore = giocatoreRepository.findById(id).get();
        model.addAttribute("giocatore", giocatore);
        model.addAttribute("squadre", squadraRepository.findAll()); 
        return "admin/formGiocatore"; 
    }

    @PostMapping("/admin/giocatore")
    public String salvaGiocatore(@Valid @ModelAttribute("giocatore") Giocatore giocatore, 
                                 BindingResult bindingResult, 
                                 @RequestParam("squadraId") Long squadraId, 
                                 Model model) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("squadre", squadraRepository.findAll()); 
            return "admin/formGiocatore"; 
        }

        Squadra squadra = squadraRepository.findById(squadraId).get();
        
        // Verifica numero di maglia duplicato
        boolean dorsalRepetido = false;
        for (Giocatore g : squadra.getGiocatori()) {
            if (g.getNumeroMaglia().equals(giocatore.getNumeroMaglia())) {
                if (giocatore.getId() == null || !g.getId().equals(giocatore.getId())) {
                    dorsalRepetido = true;
                    break;
                }
            }
        }
        
        if (dorsalRepetido) {
            model.addAttribute("erroreDorsal", "¡Error! El dorsal " + giocatore.getNumeroMaglia() + " ya lo lleva otro jugador en este equipo.");
            model.addAttribute("squadre", squadraRepository.findAll());
            return "admin/formGiocatore";
        }

        giocatore.setSquadra(squadra);
        squadra.getGiocatori().add(giocatore); 
        
        giocatoreRepository.save(giocatore);
        return "redirect:/admin/dashboard?success=true";
    }

    @GetMapping("/admin/giocatore/delete/{id}")
    public String deleteGiocatore(@PathVariable("id") Long id) {
        giocatoreRepository.deleteById(id);
        return "redirect:/admin/dashboard"; 
    }

    // ==========================================
    // ARBITRI
    // ==========================================

    @GetMapping("/admin/arbitro/add")
    public String formNuovoArbitro(Model model) {
        model.addAttribute("arbitro", new Arbitro());
        return "admin/formArbitro";
    }

    @PostMapping("/admin/arbitro")
    public String saveArbitro(@Valid @ModelAttribute("arbitro") Arbitro arbitro, 
                              BindingResult bindingResult) {
        
        if (bindingResult.hasErrors()) {
            return "admin/formArbitro"; 
        }

        arbitroRepository.save(arbitro);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/arbitro/delete/{id}")
    public String deleteArbitro(@PathVariable("id") Long id) {
        arbitroRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    // ==========================================
    // PARTITE & GOL
    // ==========================================

    @GetMapping("/admin/partita/add")
    public String formNuovaPartita(Model model) {
        model.addAttribute("partita", new Partita());
        model.addAttribute("squadre", squadraRepository.findAll()); 
        model.addAttribute("tornei", torneoRepository.findAll()); 
        model.addAttribute("arbitri", arbitroRepository.findAll()); 
        return "admin/formPartita";
    }

    @PostMapping("/admin/partita")
    public String salvaPartita(@ModelAttribute("partita") Partita partita, 
                               @RequestParam("squadraHomeId") Long squadraHomeId,
                               @RequestParam("squadraAwayId") Long squadraAwayId,
                               @RequestParam("torneoId") Long torneoId,
                               @RequestParam("arbitroId") Long arbitroId,
                               Model model) {
                               
        Squadra home = squadraRepository.findById(squadraHomeId).get();
        Squadra away = squadraRepository.findById(squadraAwayId).get();
        Torneo torneo = torneoRepository.findById(torneoId).get();
        Arbitro arbitro = arbitroRepository.findById(arbitroId).get();

        String mensajeError = null;

        if (squadraHomeId.equals(squadraAwayId)) {
            mensajeError = "¡Error! Un equipo no puede jugar contra sí mismo.";
        } else if (home.getGiocatori().size() < 15 || away.getGiocatori().size() < 15) {
            mensajeError = "¡Error! Para jugar, ambos equipos deben tener al menos 15 jugadores. "
                         + "(" + home.getNome() + " tiene " + home.getGiocatori().size() + " | " 
                         + away.getNome() + " tiene " + away.getGiocatori().size() + ").";
        }

        if (mensajeError != null) {
            model.addAttribute("errorePartita", mensajeError);
            model.addAttribute("squadre", squadraRepository.findAll());
            model.addAttribute("tornei", torneoRepository.findAll());
            model.addAttribute("arbitri", arbitroRepository.findAll());
            return "admin/formPartita"; 
        }

        partita.setSquadraHome(home);
        partita.setSquadraAway(away);
        partita.setTorneo(torneo);
        partita.setArbitro(arbitro);
        
        partitaRepository.save(partita);
        return "redirect:/admin/dashboard?success=true";
    }

    @GetMapping("/admin/partita/{id}/acta")
    public String viewActa(@PathVariable("id") Long id, Model model) {
        Partita partita = partitaRepository.findById(id).get();
        model.addAttribute("partita", partita);
        model.addAttribute("nuevoGol", new Gol());
        return "admin/actaPartita";
    }

    @PostMapping("/admin/partita/{id}/gol")
    public String addGol(@PathVariable("id") Long id,
                         @ModelAttribute("nuevoGol") Gol gol,
                         @RequestParam("marcatoreId") Long marcatoreId,
                         @RequestParam(value = "assistmanId", required = false) Long assistmanId) {

        partitaService.registrarGol(id, gol, marcatoreId, assistmanId);
        return "redirect:/admin/partita/" + id + "/acta";
    }

    @GetMapping("/admin/partita/delete/{id}")
    public String deletePartita(@PathVariable("id") Long id) {
        partitaRepository.deleteById(id);
        return "redirect:/admin/dashboard?success=true";
    }
}