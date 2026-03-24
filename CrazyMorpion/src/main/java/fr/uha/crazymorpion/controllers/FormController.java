package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.forms.Form;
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
    public List<Form> getAllForms() {
        return formService.getAllForms();
    }

    @GetMapping(value = "/{id}")
    public Form getFormById(@PathVariable Long id){
        return formService.getFormById(id);
    }

    @PostMapping
    public Form addForm(@RequestBody FormDto data) {
        return formService.addForm(data);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Form> deleteForm(@PathVariable Long id){
        return ResponseEntity.ok(formService.deleteForm(id));
    }
}
