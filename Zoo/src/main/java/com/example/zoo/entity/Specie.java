package com.example.zoo.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "specie")
public class Specie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_specie")
    private int idSpecie;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "habitat")
    private String habitat;
    
    @JsonManagedReference
    @OneToMany(mappedBy = "specie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Animale> animali;

    public Specie() {}

    public Specie(String nome, String habitat) {
        this.nome = nome;
        this.habitat = habitat;
    }

    // getter e setter
    public int getIdSpecie() {
     return idSpecie; 
    }
    public void setIdSpecie(int idSpecie) {
     this.idSpecie = idSpecie; 
    }
    public String getNome() { 
    	return nome; 
    }
    public void setNome(String nome) {
    	this.nome = nome; 
    }
    public String getHabitat() {
    	return habitat; 
    }
    public void setHabitat(String habitat) { 
    	this.habitat = habitat; 
    }
    public List<Animale> getAnimali() { 
    	return animali; 
    }
    public void setAnimali(List<Animale> animali) { 
    	this.animali = animali; 
    }
}