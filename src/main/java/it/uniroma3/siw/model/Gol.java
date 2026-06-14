package it.uniroma3.siw.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Gol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El partido en el que se marcó
    @ManyToOne
    private Partita partita;

    // El equipo que marcó el gol (para saber si es Local o Visitante)
    @ManyToOne
    private Squadra squadra;

    // El jugador que marca
    @ManyToOne
    private Giocatore marcatore;

    // El jugador que asiste (puede ser null/vacío)
    @ManyToOne
    private Giocatore assistman;

    // El tipo de gol (Jugada, Cabeza, Falta, Penalti...)
    private String tipoGol;

    // Opcional pero queda muy pro: el minuto del gol
    private Integer minuto;

    // --- GETTERS Y SETTERS ---
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Partita getPartita() { return partita; }
    public void setPartita(Partita partita) { this.partita = partita; }

    public Squadra getSquadra() { return squadra; }
    public void setSquadra(Squadra squadra) { this.squadra = squadra; }

    public Giocatore getMarcatore() { return marcatore; }
    public void setMarcatore(Giocatore marcatore) { this.marcatore = marcatore; }

    public Giocatore getAssistman() { return assistman; }
    public void setAssistman(Giocatore assistman) { this.assistman = assistman; }

    public String getTipoGol() { return tipoGol; }
    public void setTipoGol(String tipoGol) { this.tipoGol = tipoGol; }

    public Integer getMinuto() { return minuto; }
    public void setMinuto(Integer minuto) { this.minuto = minuto; }
}
