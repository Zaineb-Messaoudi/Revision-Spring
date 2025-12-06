package tn.com.clinique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.com.clinique.entities.Medecin;
import tn.com.clinique.entities.RendezVous;
@Repository

public interface MedecinRepository extends JpaRepository<Medecin,Long> {
}
