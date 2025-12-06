package tn.com.clinique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.com.clinique.entities.Patient;
import tn.com.clinique.entities.RendezVous;
@Repository

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
