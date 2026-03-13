package com.example.zoo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.zoo.entity.Animale;
import com.example.zoo.entity.Specie;
import com.example.zoo.repository.AnimaleRepository;
import com.example.zoo.repository.SpecieRepository;

@Controller
public class WebController {

    private final AnimaleRepository animaleRepository;
    private final SpecieRepository specieRepository;

    public WebController(AnimaleRepository animaleRepository, SpecieRepository specieRepository) {
        this.animaleRepository = animaleRepository;
        this.specieRepository = specieRepository;
    }

    // Mostra la tabella degli animali + form
    @GetMapping("/animali-tabella")
    public String mostraAnimali(Model model) {
        model.addAttribute("animali", animaleRepository.findAll());   // lista per la tabella
        model.addAttribute("animaleForm", new Animale());             // oggetto per il form
        model.addAttribute("specieList", specieRepository.findAll()); // lista specie per select
        return "animali";
    }

    // Aggiunge un nuovo animale dal form
    @PostMapping("/animali-aggiorna")
    public String aggiungiAnimale(@ModelAttribute("animaleForm") Animale animale) {
        animaleRepository.save(animale);
        return "redirect:/animali-tabella"; // ricarica pagina con tabella aggiornata
    }

    @GetMapping("/specie-tabella")
    public String mostraSpecie(Model model) {
        model.addAttribute("specie", specieRepository.findAll());  // lista per la tabella
        model.addAttribute("specieForm", new Specie());           // oggetto per il form
        return "specie";
    }

    // Aggiunge una nuova specie dal form
    @PostMapping("/specie-aggiorna")
    public String aggiungiSpecie(@ModelAttribute("specieForm") Specie specie) {
        specieRepository.save(specie);
        return "redirect:/specie-tabella"; // ricarica la pagina e aggiorna la tabella
    }
    
    // metodo che elimina un animale per id
    @PostMapping("/animali-elimina/{id}")
    public String eliminaAnimale(@PathVariable int id) {
        animaleRepository.deleteById(id); 
        return "redirect:/animali-tabella"; 
    }
    
    
    // metodo che elimina una specie dal id
    @PostMapping("/specie-elimina/{id}")
    public String eliminaSpecie(@PathVariable int id) {
        specieRepository.deleteById(id);
        return "redirect:/specie-tabella";
    }
    
    
    
}

