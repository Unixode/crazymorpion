package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.forms.Form;
import fr.uha.crazymorpion.forms.Grille;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.NoSuchElementException;

@Service
public class GrilleService {
    private ArrayList<Grille> grilles = new ArrayList<>();

    @Autowired
    private FormService formService;

    public ArrayList<Grille> getGrilles() {
        return grilles;
    }

    public Grille getGrilleIndex(int index){
        if(index >= grilles.size() ||  index < 0){
            throw new NoSuchElementException("La grille recherché n'existe pas");
        }
        return grilles.get(index);
    }

    public ArrayList<GrilleResponseDto> getAllGrilles(){
        ArrayList<GrilleResponseDto> data = new ArrayList<>();
        for (int i = 0; i < grilles.size(); i++) {
            data.add(new GrilleResponseDto(grilles.get(i).getTaille(), i));
        }
        return data;
    }

    public Grille createGrille(GrilleDto data){
        int taille = data.getTaille();

        if(taille == 10 || taille == 20){
            Grille grille = new Grille(taille);
            grilles.add(grille);
            return grille;
        }
        throw new IllegalArgumentException("La taille que vous avez sélectionné n'est pas disponible");
    }

    public Grille addFormGrille(int indexGrille, FormDto data){
        Grille grille = getGrilleIndex(indexGrille);
        Form form = formService.createForm(data);
        grille.ajouterForm(form);
        return grille;
    }

    public Grille deleteGrille(int index){
        if(index >= grilles.size() ||  index < 0){
            throw new NoSuchElementException("La grille que vous souhaitez supprimer n'existe pas");
        }
        return grilles.remove(index);
    }

}
