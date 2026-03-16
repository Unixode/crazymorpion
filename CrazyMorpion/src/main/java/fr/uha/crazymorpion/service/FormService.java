package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.forms.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.NoSuchElementException;

@Service
public class FormService {
    private ArrayList<Form> forms =  new ArrayList<>();

    public ArrayList<Form> getAllForms() {
        return forms;
    }

    public Form getFormIndex(int index) {
        if (index < 0 || index >= forms.size()) {
            System.out.println("L'index est invalide");
            throw new NoSuchElementException("L'index est invalide : " + index);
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

        return switch (type) {
            case "Cercle" -> new Cercle(data.getRayon(), couleur);
            case "Triangle" -> new Triangle(data.getBase(), couleur);
            case "Rectangle" -> new Rectangle(data.getLongueur(), data.getLargeur(), couleur);
            case "Carré" -> new Carre(data.getCote(), couleur);
            default -> throw new IllegalArgumentException("Le type n'est pas valide : " + type);
        };

    }

    public Form deleteForm(int index){
        if(index < 0 || index >= forms.size()){
            System.out.println("L'index est invalide");
            throw new NoSuchElementException("L'index est invalide : " + index);
        }
        return forms.remove(index);
    }
}
