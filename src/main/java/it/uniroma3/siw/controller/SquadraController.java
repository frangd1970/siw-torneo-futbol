package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import it.uniroma3.siw.model.Squadra;
import it.uniroma3.siw.repository.SquadraRepository;

@Controller
public class SquadraController {

    @Autowired
    private SquadraRepository squadraRepository;

    // Mostrar detalles de un equipo público
    @GetMapping("/squadra/{id}")
    public String getSquadra(@PathVariable("id") Long id, Model model) {
        Squadra squadra = squadraRepository.findById(id).get();
        model.addAttribute("squadra", squadra);
        return "squadra.html";
    }
}