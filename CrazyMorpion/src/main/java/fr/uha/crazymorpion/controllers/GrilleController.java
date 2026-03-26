package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.dto.JoueurDto;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.forms.Joueur;
import fr.uha.crazymorpion.service.GrilleService;
import fr.uha.crazymorpion.service.JoueurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grilles")
public class GrilleController {
    private final GrilleService grilleService;
    private final JoueurService joueurService;

    public GrilleController(GrilleService grilleService,  JoueurService joueurService) {
        this.grilleService = grilleService;
        this.joueurService = joueurService;
    }

    @GetMapping
    public List<GrilleResponseDto> getAllGrilles() {
        return grilleService.getAllGrilles();
    }

    @GetMapping(value = "/{id}")
    public GrilleResponseDto getGrilleIndex(@PathVariable Long id) {
        return grilleService.getGrilleById(id);
    }

    @GetMapping(value="/{id}/victoire")
    public String checkVictoire(@PathVariable Long id) {
        return grilleService.checkVictoire(id);
    }

    @PostMapping
    public Grille createGrille(@RequestBody GrilleDto data){
        return grilleService.createGrille(data);
    }

    @PostMapping(value = "/{id}/forme")
    public GrilleResponseDto addFormGrille(@RequestBody FormDto data, @PathVariable Long id){
        return grilleService.addFormGrille(id, data);
    }

    @PostMapping("/{id}/joueurs")
    public Joueur createJoueur(@RequestBody JoueurDto data, @PathVariable Long id){
        return joueurService.createJoueur(data, id);
    }

    @DeleteMapping(value = "/{id}")
    public Grille deleteGrille(@PathVariable Long id){
        return grilleService.deleteGrille(id);
    }
}
