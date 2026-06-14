package it.uniroma3.siw.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.uniroma3.siw.model.Torneo;
import it.uniroma3.siw.repository.TorneoRepository;

@Service
public class TorneoService {

    @Autowired
    private TorneoRepository torneoRepository;

    // Con @Transactional aseguramos que la operación sea segura
    @Transactional
    public Torneo saveTorneo(Torneo torneo) {
        return torneoRepository.save(torneo);
    }

    @Transactional
    public void deleteTorneo(Long id) {
        torneoRepository.deleteById(id);
    }

    @Transactional
    public Torneo findById(Long id) {
        return torneoRepository.findById(id).orElse(null);
    }

    @Transactional
    public List<Torneo> findAll() {
        return (List<Torneo>) torneoRepository.findAll();
    }
}