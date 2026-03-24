package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.forms.Form;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.repository.GrilleRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class GrilleService {
    private GrilleRepository grilleRepository;

    private FormService formService;

    public GrilleService(FormService formService,  GrilleRepository grilleRepository) {
        this.formService = formService;
        this.grilleRepository = grilleRepository;
    }

    public List<Grille> getGrilles() {
        return grilleRepository.findAll();
    }

    public Grille getGrilleById(Long id){
        return grilleRepository.findById(id)
                .orElseThrow(()->new NoSuchElementException("La grille n'existe pas"));
    }

    public List<GrilleResponseDto> getAllGrilles(){
        ArrayList<GrilleResponseDto> data = new ArrayList<>();
        List<Grille> grilles = grilleRepository.findAll();
        for (Grille grille : grilles) {
            data.add(new GrilleResponseDto(grille.getTaille(), grille.getId()));
        }
        return data;
    }

    public Grille createGrille(GrilleDto data){
        int taille = data.getTaille();
        Grille grille = new Grille(taille);
        grille.setTaille(taille);

        if(taille == 10 || taille == 20){
            grilleRepository.save(grille);
            return grille;
        }
        throw new IllegalArgumentException("La taille que vous avez sélectionné n'est pas disponible");
    }

    public Grille addFormGrille(Long id, FormDto data){
        Grille grille = getGrilleById(id);
        Form form = formService.createForm(data);
        grille.getFormes().add(form);
        grilleRepository.save(grille);
        return grille;
    }

    public Grille deleteGrille(Long id){
        Grille grille = getGrilleById(id);
        grilleRepository.delete(grille);
        return grille;
    }

}
