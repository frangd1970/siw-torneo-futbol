package it.uniroma3.siw.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Utente;
import it.uniroma3.siw.repository.UtenteRepository;

@Service
public class UtenteService {

    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Guardamos al usuario asegurando que la contraseña se encripta
    @Transactional
    public Utente registerUser(Utente utente, String ruolo) {
        utente.setPassword(passwordEncoder.encode(utente.getPassword()));
        utente.setRuolo(ruolo); // Aquí le pasaremos "USER" o "ADMIN"
        return utenteRepository.save(utente);
    }
}