package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.forms.*;
import fr.uha.crazymorpion.repository.FormRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class FormService {
    private final FormRepository formRepository;

    public FormService(FormRepository formRepository) {
        this.formRepository = formRepository;
    }

    public List<Form> getAllForms() {
        return formRepository.findAll();
    }

    public Form getFormById(long id) {
        return formRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("La forme n'existe pas : " + id));
    }

    public Form addForm(FormDto data) {
        Form form = createForm(data, 1);
        formRepository.save(form);
        return form;
    }

    public Form createForm(FormDto data, int taille) {
        String type = data.getType();
        String couleur = data.getCouleur();

        Form form = switch (type) {
            case "Cercle" -> new Cercle(taille/2.0,  couleur);
            case "Triangle" -> new Triangle(taille,  couleur);
            case "Rectangle" -> new Rectangle(taille, taille/2, couleur);
            case "Carré" -> new Carre(taille, couleur);
            default -> throw new IllegalArgumentException("Le type n'est pas valide : " + type);
        };
        form.setLigne(data.getLigne());
        form.setColonne(data.getColonne());
        return form;

    }

    public Form deleteForm(long id){
        Form form = getFormById(id);
        formRepository.deleteById(id);
        return form;
    }
}
