package fr.uha.crazymorpion.repository;

import fr.uha.crazymorpion.forms.Grille;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrilleRepository extends JpaRepository<Grille, Long> {
}
