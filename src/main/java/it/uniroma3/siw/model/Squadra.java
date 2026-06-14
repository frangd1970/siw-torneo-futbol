package it.uniroma3.siw.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Squadra {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private Integer annoDiFondazione;
    private String citta;
    private String logo;
  

    // Relación: Un equipo tiene muchos jugadores
    @OneToMany(mappedBy = "squadra")
    private List<Giocatore> giocatori;

    // Relación: Un equipo participa en muchos torneos
    @ManyToMany(mappedBy = "squadre")
    private List<Torneo> tornei;


    // --- GETTERS Y SETTERS ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnnoDiFondazione() {
        return annoDiFondazione;
    }

    public void setAnnoDiFondazione(Integer annoDiFondazione) {
        this.annoDiFondazione = annoDiFondazione;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public List<Giocatore> getGiocatori() {
        return giocatori;
    }

    public void setGiocatori(List<Giocatore> giocatori) {
        this.giocatori = giocatori;
    }

    public List<Torneo> getTornei() {
        return tornei;
    }

    public void setTornei(List<Torneo> tornei) {
        this.tornei = tornei;
    }
    
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    
   
}