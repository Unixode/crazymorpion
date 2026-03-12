package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.service.GrilleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/grilles")
public class GrilleController {
    @Autowired
    private GrilleService grilleService;

    @GetMapping
    public ArrayList<GrilleResponseDto> getAllGrilles() {
        return grilleService.getAllGrilles();
    }

    @GetMapping(value = "/{index}")
    public Grille getGrilleIndex(@PathVariable int index) {
        return grilleService.getGrilleIndex(index);
    }

    @PostMapping
    public Grille createGrille(@RequestBody GrilleDto data){
        return grilleService.createGrille(data);
    }

    @PostMapping(value = "/{index}/forme")
    public Grille addFormGrille(@RequestBody FormDto data, @PathVariable int index){
        return grilleService.addFormGrille(index, data);
    }

    @DeleteMapping(value = "/{index}")
    public Grille deleteGrille(@PathVariable int index){
        return grilleService.deleteGrille(index);
    }
}
