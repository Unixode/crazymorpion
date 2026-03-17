package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.dto.GrilleDto;
import fr.uha.crazymorpion.dto.GrilleResponseDto;
import fr.uha.crazymorpion.entity.FormEntity;
import fr.uha.crazymorpion.entity.GrilleEntity;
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

    public List<GrilleEntity> getGrilles() {
        return grilleRepository.findAll();
    }

    public GrilleEntity getGrilleById(Long id){
        return grilleRepository.findById(id)
                .orElseThrow(()->new NoSuchElementException("La grille n'existe pas"));
    }

    public List<GrilleResponseDto> getAllGrilles(){
        ArrayList<GrilleResponseDto> data = new ArrayList<>();
        List<GrilleEntity> grilles = grilleRepository.findAll();
        for (GrilleEntity grille : grilles) {
            data.add(new GrilleResponseDto(grille.getTaille(), grille.getId()));
        }
        return data;
    }

    public GrilleEntity createGrille(GrilleDto data){
        int taille = data.getTaille();
        GrilleEntity grilleEntity = new GrilleEntity();
        grilleEntity.setTaille(taille);

        if(taille == 10 || taille == 20){
            grilleRepository.save(grilleEntity);
            return grilleEntity;
        }
        throw new IllegalArgumentException("La taille que vous avez sélectionné n'est pas disponible");
    }

    public GrilleEntity addFormGrille(Long id, FormDto data){
        GrilleEntity grilleEntity = getGrilleById(id);
        FormEntity formEntity = formService.createForm(data);
        grilleEntity.getFormes().add(formEntity);
        grilleRepository.save(grilleEntity);
        return grilleEntity;
    }

    public GrilleEntity deleteGrille(Long id){
        GrilleEntity grilleEntity = getGrilleById(id);
        grilleRepository.delete(grilleEntity);
        return grilleEntity;
    }

}
