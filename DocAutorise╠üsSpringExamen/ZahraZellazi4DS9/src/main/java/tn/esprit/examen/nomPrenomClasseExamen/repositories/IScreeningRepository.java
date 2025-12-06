package tn.esprit.examen.nomPrenomClasseExamen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Film;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Screening;

public interface IScreeningRepository  extends JpaRepository<Screening, Long> {
}
