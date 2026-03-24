package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.JoueurDto;
import fr.uha.crazymorpion.forms.Joueur;
import fr.uha.crazymorpion.service.JoueurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/joueurs")
public class JoueurController {

    private JoueurService  joueurService;

    public JoueurController(JoueurService joueurService) {
        this.joueurService = joueurService;
    }

    @GetMapping
    public List<Joueur> getJoueur(){
        return joueurService.getAllJoueurs();
    }

    @GetMapping("/{id}")
    public Joueur getJoueurById(@PathVariable Long id){
        return joueurService.getJoueurById(id);
    }

    @DeleteMapping("/{id}")
    public Joueur deleteJoueur(@PathVariable Long id){
        return joueurService.deleteJoueurById(id);
    }

}
