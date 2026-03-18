package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.entity.FormEntity;
import fr.uha.crazymorpion.service.FormService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/forms")
public class FormController {

    private FormService formService;

    public FormController(FormService formService) {
        this.formService = formService;
    }

    @GetMapping
    public List<FormEntity> getAllForms() {
        return formService.getAllForms();
    }

    @GetMapping(value = "/{id}")
    public FormEntity getFormById(@PathVariable Long id){
        return formService.getFormById(id);
    }

    @PostMapping
    public FormEntity addForm(@RequestBody FormDto data) {
        return formService.addForm(data);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<FormEntity> deleteForm(@PathVariable Long id){
        return ResponseEntity.ok(formService.deleteForm(id));
    }
}
