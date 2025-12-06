package tn.esprit.foyer.services;

import tn.esprit.foyer.models.Foyer;

import java.util.List;

public interface FoyerService {
    List<Foyer> getFoyersByNumeroChambres(List<Long> numeros);
    public Foyer ajouterFoyerAvecBlocsAssociés(Foyer foyer);
}
