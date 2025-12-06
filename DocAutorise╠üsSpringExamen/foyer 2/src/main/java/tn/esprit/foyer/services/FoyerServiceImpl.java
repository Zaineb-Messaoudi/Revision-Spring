package tn.esprit.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.models.Bloc;
import tn.esprit.foyer.models.Foyer;
import tn.esprit.foyer.repositories.FoyerRepository;

import java.util.List;

@Service
public class FoyerServiceImpl implements FoyerService {
    @Autowired
    private FoyerRepository foyerRepository;

    @Override
    public List<Foyer> getFoyersByNumeroChambres(List<Long> numeros) {
        return foyerRepository.findFoyersByChambreNumeros(numeros);
    }

    //////////////

    @Override
    public Foyer ajouterFoyerAvecBlocsAssociés(Foyer foyer) {
        // Associer chaque bloc au foyer avant de sauvegarder
        if (foyer.getBlocs() != null ) {
            for (Bloc bloc : foyer.getBlocs()) {
                bloc.setFoyer(foyer);
            }
        }

        return foyerRepository.save(foyer); // Sauvegarde en cascade si la relation est bien définie
    }


}
