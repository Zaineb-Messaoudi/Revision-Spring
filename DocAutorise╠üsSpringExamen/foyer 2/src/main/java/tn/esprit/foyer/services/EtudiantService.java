package tn.esprit.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.foyer.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.util.List;

public interface EtudiantService {
    List<String> getNomsEtudiantsAvecReservationValideAnneeCourante();

}
