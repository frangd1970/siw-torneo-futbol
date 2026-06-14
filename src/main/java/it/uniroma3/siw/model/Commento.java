package it.uniroma3.siw.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Commento {

    // --- 1. LAS VARIABLES (Los datos que se guardan en la base de datos) ---

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length = 500)
    private String testo; 

    private LocalDateTime dataEOra; 

    @ManyToOne
    private Utente autore; 

    @ManyToOne
    private Partita partita;


    // --- 2. LOS MÉTODOS (Getters y Setters para poder usar las variables) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTesto() { return testo; }
    public void setTesto(String testo) { this.testo = testo; }

    public LocalDateTime getDataEOra() { return dataEOra; }
    public void setDataEOra(LocalDateTime dataEOra) { this.dataEOra = dataEOra; }

    public Utente getAutore() { return autore; }
    public void setAutore(Utente autore) { this.autore = autore; }

    public Partita getPartita() { return partita; }
    public void setPartita(Partita partita) { this.partita = partita; }
}