package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.JoueurDto;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.forms.Joueur;
import fr.uha.crazymorpion.repository.GrilleRepository;
import fr.uha.crazymorpion.repository.JoueurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class JoueurService {
    private final JoueurRepository joueurRepository;
    private final GrilleRepository grilleRepository;

    public JoueurService(JoueurRepository joueurRepository,  GrilleRepository grilleRepository) {
        this.joueurRepository = joueurRepository;
        this.grilleRepository = grilleRepository;
    }

    public List<Joueur> getAllJoueurs() {
        return joueurRepository.findAll();
    }

    public Joueur getJoueurById(Long idJoueur) {
        return joueurRepository.findById(idJoueur)
                .orElseThrow(() -> new NoSuchElementException("Joueur n'existe pas"));
    }

    public Joueur createJoueur(JoueurDto data, Long grilleId){
        String nom =  data.getNom();
        String couleur  =  data.getCouleur();
        String typeForm = data.getTypeForm();
        Grille grille = grilleRepository.findById(grilleId)
                .orElseThrow(() -> new NoSuchElementException("Grille n'existe pas"));

        Joueur joueur = new Joueur(nom, couleur, typeForm);
        joueur.setGrille(grille);
        joueurRepository.save(joueur);
        return joueur;
    }

    public Joueur deleteJoueurById(Long id) {
        Joueur joueur = getJoueurById(id);
        joueurRepository.delete(joueur);
        return joueur;
    }
}
