package it.uniroma3.siw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.repository.PartitaRepository;
import it.uniroma3.siw.service.UtenteService;

@Controller
public class AuthController {

    @Autowired
    private UtenteService utenteService;
    
    @Autowired
    private PartitaRepository partitaRepository;
    
    @Autowired
    private it.uniroma3.siw.repository.TorneoRepository torneoRepository;

    // Muestra la pantalla de Login
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Busca el archivo login.html
    }

    // Muestra la pantalla de Registro
    @GetMapping("/registro")
    public String showRegisterForm() {
        return "registro"; // Busca el archivo registro.html
    }

    // Recibe los datos del formulario de registro y guarda al usuario
    @PostMapping("/registro")
    public String registerUser(@RequestParam String username, @RequestParam String password, Model model) {
        try {
            Utente nuovoUtente = new Utente();
            nuovoUtente.setUsername(username);
            nuovoUtente.setPassword(password);
            
            // Por defecto, todos los que se registran por la web son "USER". 
            // Al ADMIN lo crearemos luego nosotros directamente.
            utenteService.registerUser(nuovoUtente, "USER");
            
            return "redirect:/login?registrado=true";
        } catch (Exception e) {
            model.addAttribute("error", "El nombre de usuario ya existe");
            return "registro";
        }
    }
       
 // 1. LA PORTADA (Solo envía los torneos, ya no envía los partidos)
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tornei", torneoRepository.findAll());
        return "index";
    }

 
}