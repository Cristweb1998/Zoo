package com.example.zoo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.zoo.entity.Specie;
import com.example.zoo.repository.SpecieRepository;

@RestController
@RequestMapping("/specie")
public class SpecieController {

    private final SpecieRepository repository;

    // Costruttore
    public SpecieController(SpecieRepository repository) {
        this.repository = repository;
    }

    // restituisce tutte le specie
    @GetMapping
    public List<Specie> tutteLeSpecie() {
        return repository.findAll();
    }

    //  restituisce una specie per id
    @GetMapping("/{id}")
    public Specie trovaSpecie(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

  
}