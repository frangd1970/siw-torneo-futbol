package it.uniroma3.siw.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class VotoMvp {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Partita partita;

    @ManyToOne
    private Utente utente;

    @ManyToOne
    private Giocatore giocatoreVotado;

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Partita getPartita() { return partita; }
    public void setPartita(Partita partita) { this.partita = partita; }

    public Utente getUtente() { return utente; }
    public void setUtente(Utente utente) { this.utente = utente; }

    public Giocatore getGiocatoreVotado() { return giocatoreVotado; }
    public void setGiocatoreVotado(Giocatore giocatoreVotado) { this.giocatoreVotado = giocatoreVotado; }
}