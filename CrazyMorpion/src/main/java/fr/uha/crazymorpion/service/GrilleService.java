package fr.uha.crazymorpion.service;

import fr.uha.crazymorpion.dto.*;
import fr.uha.crazymorpion.forms.Form;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.forms.Joueur;
import fr.uha.crazymorpion.repository.GrilleRepository;
import fr.uha.crazymorpion.repository.JoueurRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class GrilleService {
    private final JoueurRepository joueurRepository;
    private GrilleRepository grilleRepository;

    private FormService formService;

    public GrilleService(FormService formService, GrilleRepository grilleRepository, JoueurRepository joueurRepository) {
        this.formService = formService;
        this.grilleRepository = grilleRepository;
        this.joueurRepository = joueurRepository;
    }

    private Grille findGrilleById(Long id) {
        return grilleRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("La grille n'existe pas"));
    }

    public GrilleResponseDto getGrilleById(Long id){
        Grille grille = findGrilleById(id);
        List<JoueurResponseDto> joueurs = new ArrayList<>();
        List<FormResponseDto> forms = new ArrayList<>();
        for (Joueur j : grille.getJoueurs()) {
            joueurs.add(new JoueurResponseDto(j.getId(), j.getNom(), j.getCouleur(), j.getTypeForm()));
        }
        for (Form f : grille.getFormes()){
            forms.add(new FormResponseDto(f.getNom(), f.getCouleur(), f.getLigne(), f.getColonne()));
        }
        return new GrilleResponseDto(grille.getTaille(), grille.getId(), joueurs, forms, grille.getAireTotal(),  grille.getPerimetreTotal());
    }

    public List<GrilleResponseDto> getAllGrilles(){
        ArrayList<GrilleResponseDto> data = new ArrayList<>();
        List<Grille> grilles = grilleRepository.findAll();
        for (Grille grille : grilles) {
            data.add(new GrilleResponseDto(grille.getTaille(), grille.getId(), new ArrayList<>(), new ArrayList<>(), grille.getAireTotal(), grille.getPerimetreTotal()));
        }
        return data;
    }

    public Grille createGrille(GrilleDto data){
        int taille = data.getTaille();
        Grille grille = new Grille(taille);
        grille.setTaille(taille);

        if(taille == 3 ||taille == 10 || taille == 20){
            grilleRepository.save(grille);
            return grille;
        }
        throw new IllegalArgumentException("La taille que vous avez sélectionné n'est pas disponible");
    }

    public GrilleResponseDto addFormGrille(Long id, FormDto data){
        Grille grille = findGrilleById(id);
        Form form = formService.createForm(data, grille.getTaille());
        grille.getFormes().add(form);
        grilleRepository.save(grille);
        return getGrilleById(id);
    }

    public Grille deleteGrille(Long id){
        Grille grille = findGrilleById(id);
        grilleRepository.delete(grille);
        return grille;
    }

    public String checkVictoire(Long grilleID){
        Grille grille = findGrilleById(grilleID);
        List<Form> formes = grille.getFormes();
        int taille = grille.getTaille();
        int alignement = switch(taille){
            case 3 ->3;
            case 10 ->5;
            case 20 ->10;
            default -> throw new IllegalArgumentException("Taille non supporté");
        };

        String[][] plateau = new String[taille][taille];
        for (Form f :  formes) {
            plateau[f.getLigne()][f.getColonne()] = f.getCouleur();
        }

        if(formes.size() == taille * taille ){
            return "egalite";
        }
        //verif des lignes
        for(int ligne =0; ligne < taille; ligne++){
            for(int colonne=0; colonne <= taille-alignement; colonne++){
                String couleur = plateau[ligne][colonne];
                if(couleur == null){
                    continue;
                }
                int count = 0;
                for (int i = 0; i < alignement; i++) {
                    if (couleur.equals(plateau[ligne][colonne+i])){
                        count += 1;
                    }
                }
                if (count == alignement){
                    return couleur;
                }
                
            }
        }
        //verif des colonnes
        for (int colonne = 0; colonne < taille; colonne++) {
            for (int ligne = 0; ligne <= taille-alignement; ligne++) {
                String couleur = plateau[ligne][colonne];
                if(couleur == null){
                    continue;
                }
                int count = 0;
                for (int i = 0; i < alignement; i++) {
                    if (couleur.equals(plateau[ligne+i][colonne])){
                        count += 1;
                    }
                }
                if (count == alignement){
                    return couleur;
                }
            }
        }
        //verif de la diagonal principal
        for (int ligne = 0; ligne <= taille-alignement; ligne++) {
            for (int colonne = 0; colonne <= taille-alignement; colonne++) {
                String couleur = plateau[ligne][colonne];
                if(couleur == null) continue;
                int count = 0;
                for (int i = 0; i < alignement; i++) {
                    if (couleur.equals(plateau[ligne+i][colonne+i])){
                        count += 1;
                    }
                }
                if (count == alignement){
                    return couleur;
                }
            }
        }
        //verif de la diagonal secondaire
        for (int ligne = 0; ligne <= taille-alignement; ligne++) {
            for(int colonne = taille-1; colonne >= alignement-1; colonne--){
                String couleur = plateau[ligne][colonne];
                if(couleur == null) continue;
                int count = 0;
                for (int i = 0; i < alignement; i++) {
                    if (couleur.equals(plateau[ligne+i][colonne-i])){
                        count += 1;
                    }
                }
                if (count == alignement){
                    return couleur;
                }
            }
        }

        return null;
    }

}
