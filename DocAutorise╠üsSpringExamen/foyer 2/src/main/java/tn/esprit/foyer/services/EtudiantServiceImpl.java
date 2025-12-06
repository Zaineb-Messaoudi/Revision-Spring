package tn.esprit.foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.models.Foyer;
import tn.esprit.foyer.repositories.EtudiantRepository;
import tn.esprit.foyer.repositories.FoyerRepository;

import java.time.LocalDate;
import java.util.List;
@Service
public class EtudiantServiceImpl implements EtudiantService {
    @Autowired

    private EtudiantRepository etudiantRepository;

    @Override
    public List<String> getNomsEtudiantsAvecReservationValideAnneeCourante() {
        int currentYear = LocalDate.now().getYear();
        return etudiantRepository.findNomsEtudiantsAvecReservationValidePourAnnee(currentYear);
    }




}
