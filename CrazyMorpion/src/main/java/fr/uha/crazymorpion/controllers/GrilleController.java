package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.entity.GrilleEntity;
import fr.uha.crazymorpion.service.GrilleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grilles")
public class GrilleController {
    private final GrilleService grilleService;

    public GrilleController(GrilleService grilleService) {
        this.grilleService = grilleService;
    }

    @GetMapping
    public List<GrilleResponseDto> getAllGrilles() {
        return grilleService.getAllGrilles();
    }

    @GetMapping(value = "/{id}")
    public GrilleEntity getGrilleIndex(@PathVariable Long id) {
        return grilleService.getGrilleById(id);
    }

    @PostMapping
    public GrilleEntity createGrille(@RequestBody GrilleDto data){
        return grilleService.createGrille(data);
    }

    @PostMapping(value = "/{id}/forme")
    public GrilleEntity addFormGrille(@RequestBody FormDto data, @PathVariable Long id){
        return grilleService.addFormGrille(id, data);
    }

    @DeleteMapping(value = "/{id}")
    public GrilleEntity deleteGrille(@PathVariable Long id){
        return grilleService.deleteGrille(id);
    }
}
