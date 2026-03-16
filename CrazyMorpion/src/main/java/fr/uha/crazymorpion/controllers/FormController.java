package fr.uha.crazymorpion.controllers;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.forms.*;
import fr.uha.crazymorpion.service.FormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/forms")
public class FormController {

    private FormService formService;

    public FormController(FormService formService) {
        this.formService = formService;
    }

    @GetMapping
    public ArrayList<Form> getAllForms() {
        return formService.getAllForms();
    }

    @GetMapping(value = "/{index}")
    public Form getFormIndex(@PathVariable int index){
        return formService.getFormIndex(index);
    }

    @PostMapping
    public Form addForm(@RequestBody FormDto data) {
        return formService.addForm(data);
    }

    @DeleteMapping(value = "/{index}")
    public ResponseEntity<Form> deleteForm(@PathVariable int index){
        return ResponseEntity.ok(formService.deleteForm(index));
    }
}
