package com.example.zoo.entity;


import jakarta.persistence.*;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "animali")
public class Animale {

	  @Id
	    @Column(name = "id_animale")
	    private int idAnimale;

	    @Column(name = "nome")
	    private String nome;

	    @Column(name = "peso")
	    private double peso;

	    @Column(name = "data_di_nascita")
	    private LocalDate dataDiNascita;
	    
	    @JsonBackReference
	    @ManyToOne
	    @JoinColumn(name = "id_specie")
	    private Specie specie;

    public Animale() {}

    public Animale(int idAniamale, String nome, double peso, LocalDate dataDiNascita) {
        this.idAnimale = idAniamale;
        this.nome = nome;
        this.peso = peso;
        this.dataDiNascita = dataDiNascita;
    }
    
    public int getId() {
     return idAnimale;
    }
    
    public void setId(int idAnimale) {
    	this.idAnimale=idAnimale;
    }
    
    public String getNome() {
    	return nome;
    }
    
    public void setNome(String nome) {
    	this.nome = nome;
    }
    
    public double getPeso() {
    	return peso;
    }
    
    public void setPeso(double peso) {
    	this.peso= peso;
    }
    
public LocalDate getDataDiNascita () {
	return dataDiNascita;
}

public void setDataDiNascita( LocalDate dataDiNascita) {
	this.dataDiNascita= dataDiNascita;
}

  public Specie getSpecie() {
    return specie;
  }

 public void setSpecie(Specie specie) {
    this.specie = specie;
}

}
