package it.uniroma3.siw.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Partita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dataEOra;
    private String luogo; // [cite: 44]
    private Integer goalsHome; // [cite: 45]
    private Integer goalsAway; // [cite: 46]
    private String stato; // es. SCHEDULED, PLAYED [cite: 47]
    @OneToMany(mappedBy = "partita", cascade = CascadeType.ALL)
    private List<Gol> reti;

    // Un partido pertenece a un torneo [cite: 50]
    @ManyToOne
    private Torneo torneo;

    // Un partido involucra a dos equipos (Local y Visitante) [cite: 51]
    @ManyToOne
    private Squadra squadraHome;

    @ManyToOne
    private Squadra squadraAway;

    // Un partido tiene un árbitro [cite: 52]
    @ManyToOne
    private Arbitro arbitro;
    
 // Añade esto junto al resto de variables
    @jakarta.persistence.OneToMany(mappedBy = "partita", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private java.util.List<VotoMvp> votiMvp;

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getDataEOra() { return dataEOra; }
    public void setDataEOra(LocalDateTime dataEOra) { this.dataEOra = dataEOra; }
    public String getLuogo() { return luogo; }
    public void setLuogo(String luogo) { this.luogo = luogo; }
    public Integer getGoalsHome() { return goalsHome; }
    public void setGoalsHome(Integer goalsHome) { this.goalsHome = goalsHome; }
    public Integer getGoalsAway() { return goalsAway; }
    public void setGoalsAway(Integer goalsAway) { this.goalsAway = goalsAway; }
    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }
    public Torneo getTorneo() { return torneo; }
    public void setTorneo(Torneo torneo) { this.torneo = torneo; }
    public Squadra getSquadraHome() { return squadraHome; }
    public void setSquadraHome(Squadra squadraHome) { this.squadraHome = squadraHome; }
    public Squadra getSquadraAway() { return squadraAway; }
    public void setSquadraAway(Squadra squadraAway) { this.squadraAway = squadraAway; }
    public Arbitro getArbitro() { return arbitro; }
    public void setArbitro(Arbitro arbitro) { this.arbitro = arbitro; }
    public List<Gol> getReti() { return reti; }
    public void setReti(List<Gol> reti) { this.reti = reti; }
    
    @OneToMany(mappedBy = "partita", cascade = CascadeType.ALL)
    private List<Commento> commenti;

    public List<Commento> getCommenti() {
        return commenti;
    }

    public void setCommenti(List<Commento> commenti) {
        this.commenti = commenti;
    }
}
