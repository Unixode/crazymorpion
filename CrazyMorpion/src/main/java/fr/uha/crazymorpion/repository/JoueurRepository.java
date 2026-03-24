package fr.uha.crazymorpion.repository;

import fr.uha.crazymorpion.forms.Joueur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JoueurRepository extends JpaRepository<Joueur, Long> {
}
