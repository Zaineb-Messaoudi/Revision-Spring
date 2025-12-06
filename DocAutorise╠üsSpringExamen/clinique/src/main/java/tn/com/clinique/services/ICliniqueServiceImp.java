package tn.com.clinique.services;

import jakarta.transaction.Transactional;
import tn.com.clinique.entities.Clinique;
import tn.com.clinique.entities.Medecin;
import tn.com.clinique.entities.RendezVous;

public interface ICliniqueServiceImp {
    Clinique addClinique(Clinique clinique);

    @Transactional
    Medecin addMedecinAndAssignToClinique(Medecin medecin, Long cliniqueId);

    void addRDVAndAssignMedAndPatient(RendezVous rdv, Long idMedecin, Long idPatient);
}
