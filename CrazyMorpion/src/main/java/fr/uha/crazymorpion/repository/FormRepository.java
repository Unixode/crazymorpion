package fr.uha.crazymorpion.repository;

import fr.uha.crazymorpion.entity.FormEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormRepository extends JpaRepository<FormEntity, Long> {
}
