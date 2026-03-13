package com.example.zoo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zoo.entity.Animale;
import com.example.zoo.repository.AnimaleRepository;

@RestController
@RequestMapping("/animali")
public class AnimaliController {

	private final AnimaleRepository repository;
	
	
	public AnimaliController(AnimaleRepository repository) {
		this.repository= repository;
	}
	
	
	@GetMapping
	public List<Animale> tuttiGlianimali(){
		return repository.findAll();
	}
	

    @GetMapping("/{id}")
    public Animale trovaPerId(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }
    
   
}