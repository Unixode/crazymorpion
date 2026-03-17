package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.FormDto;
import fr.uha.crazymorpion.entity.FormEntity;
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

    public List<FormEntity> getAllForms() {
        return formRepository.findAll();
    }

    public FormEntity getFormById(long id) {
        return formRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("La forme n'existe pas : " + id));
    }

    public FormEntity addForm(FormDto data) {
        FormEntity formEntity = createForm(data);
        formRepository.save(formEntity);
        return formEntity;
    }

    public FormEntity createForm(FormDto data) {
        String type = data.getType();
        String couleur = data.getCouleur();
        FormEntity formEntity = new FormEntity();
        formEntity.setNom(type);
        formEntity.setCouleur(couleur);
        formEntity.setLigne(data.getLigne());
        formEntity.setColonne(data.getColonne());

        switch (type) {
            case "Cercle" -> formEntity.setRayon(data.getRayon());
            case "Triangle" -> formEntity.setBase(data.getBase());
            case "Rectangle" -> {
                formEntity.setLongueur(data.getLongueur());
                formEntity.setLargeur(data.getLargeur());
            }
            case "Carré" -> formEntity.setCote(data.getCote());
            default -> throw new IllegalArgumentException("Le type n'est pas valide : " + type);
        };
        return formEntity;

    }

    public FormEntity deleteForm(long id){
        FormEntity form = getFormById(id);
        formRepository.deleteById(id);
        return form;
    }
}
