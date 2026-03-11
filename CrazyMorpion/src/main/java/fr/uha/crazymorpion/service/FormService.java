package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.forms.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;

@Service
public class FormService {
    private ArrayList<Form> forms =  new ArrayList<>();

    public ArrayList<Form> getAllForms() {
        return forms;
    }

    public Form getFormIndex(int index) {
        if (index < 0 || index >= forms.size()) {
            System.out.println("L'index est invalide");
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "L'index est invalide : " + index);
        }
        return forms.get(index);
    }

    public Form addForm(FormDto data) {
        Form form = createForm(data);
        forms.add(form);
        return form;
    }

    public Form createForm(FormDto data) {
        String type = data.getType();
        String couleur = data.getCouleur();

        if (type.equals("Cercle")) {
            return new Cercle(data.getRayon(), couleur);
        }
        else if (type.equals("Triangle")) {
            return new Triangle(data.getBase(), couleur);
        }
        else if (type.equals("Rectangle")) {
            return new Rectangle(data.getLongueur(), data.getLargeur(), couleur);
        }
        else if (type.equals("Carré")) {
            return new Carre(data.getCote(), couleur);
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le type est invalide : " + type);

    }

    public Form deleteForm(int index){
        if(index < 0 || index >= forms.size()){
            System.out.println("L'index est invalide");
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "L'index est invalide : " + index);
        }
        return forms.remove(index);
    }
}
