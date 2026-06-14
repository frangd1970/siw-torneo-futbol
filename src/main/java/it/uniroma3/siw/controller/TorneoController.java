package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import it.uniroma3.siw.model.Torneo;
import it.uniroma3.siw.repository.TorneoRepository;

@Controller
public class TorneoController {

    @Autowired
    private TorneoRepository torneoRepository;

    // 1. Mostrar la lista de todos los torneos (Página pública principal)
    @GetMapping("/torneo")
    public String showTornei(Model model) {
        model.addAttribute("tornei", torneoRepository.findAll());
        return "torneo"; // Apunta a tu archivo templates/torneo.html
    }

    @GetMapping("/torneo/{id}")
    public String showTorneo(@PathVariable("id") Long id, Model model) {
        Torneo torneo = torneoRepository.findById(id).get();
        model.addAttribute("torneo", torneo);
        
        // ESTA ES LA LÍNEA MÁGICA QUE TE FALTABA
        model.addAttribute("partite", torneo.getPartite()); 
        
        return "torneo"; 
    }
}