package it.uniroma3.siw.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "⚠️ El nombre no puede estar vacío ni tener solo espacios")
    private String nome;
    private Integer anno;
    private String descrizione;

    // Relación: Un torneo tiene muchos equipos
    @OneToMany
    private List<Squadra> squadre;
    
    @jakarta.persistence.OneToMany(mappedBy = "torneo", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Partita> partite;

    // --- GETTERS Y SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getAnno() { return anno; }
    public void setAnno(Integer anno) { this.anno = anno; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public List<Squadra> getSquadre() { return squadre; }
    public void setSquadre(List<Squadra> squadre) { this.squadre = squadre; }
    
    public java.util.List<Partita> getPartite() { return partite; }
    public void setPartite(java.util.List<Partita> partite) { this.partite = partite; }
}