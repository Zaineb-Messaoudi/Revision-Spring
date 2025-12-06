package tn.esprit.foyer.services;

import tn.esprit.foyer.models.Chambre;

import java.util.List;

public interface ChambreService {
    Chambre saveChambre(Chambre chambre);


    void deleteChambre(Long idChambre);



    Chambre getChambreById(Long idChambre);


    List<Chambre> getAllChambres();
    Long getNbChambresAvecReservationNonValideEtAnneeInferieure();

    Chambre affecterChambreABloc(Long num, Long idBloc);
    void desaffecterChambreDeBloc(Long num, Long idBloc);
    void nbPlacesDisponibleParChambreAnneeEnCours();

}
