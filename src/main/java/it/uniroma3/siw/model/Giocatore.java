package it.uniroma3.siw.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Giocatore {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nome;
    
    @NotBlank(message = "El apellido es obligatorio")
    private String cognome;
    
    @NotNull(message = "Debes indicar un dorsal")
    @Min(value = 1, message = "El dorsal no puede ser menor que 1")
    @Max(value = 99, message = "El dorsal no puede ser mayor que 99")
    private Integer numeroMaglia;

    @ManyToOne
    private Squadra squadra;

 
    // --- GETTERS Y SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public Integer getNumeroMaglia() { return numeroMaglia; }
    public void setNumeroMaglia(Integer numeroMaglia) { this.numeroMaglia = numeroMaglia; }

    public Squadra getSquadra() { return squadra; }
    public void setSquadra(Squadra squadra) { this.squadra = squadra; }
}
