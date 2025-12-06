package tn.com.clinique.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.com.clinique.entities.Clinique;
import tn.com.clinique.entities.Medecin;
import tn.com.clinique.entities.Patient;
import tn.com.clinique.entities.RendezVous;
import tn.com.clinique.repositories.CliniqueRespository;
import tn.com.clinique.repositories.MedecinRepository;
import tn.com.clinique.repositories.PatientRepository;
import tn.com.clinique.repositories.RendezVousRepository;

@Service
@Slf4j
@AllArgsConstructor

public class CliniqueServiceImp implements ICliniqueServiceImp{

    CliniqueRespository cliniqueRespository;
    MedecinRepository medecinRepository;
    PatientRepository patientRepository;
    RendezVousRepository rendezVousRepository;

    @Override
    public Clinique addClinique (Clinique clinique) {
        return cliniqueRespository.save(clinique);
    }

    @Override
    @Transactional
    public Medecin addMedecinAndAssignToClinique(Medecin medecin, Long cliniqueId) {
        Clinique clinique = cliniqueRespository.findById(cliniqueId).orElse(null);
        clinique.getMedecins().add(medecin);
        log.info("le medecin : " + medecin.getNomMedecin() + " a été ajouté avec succès à la clinique : " + clinique.getNomClinique());
        return medecinRepository.save(medecin);
    }
    @Override
    public void addRDVAndAssignMedAndPatient(RendezVous rdv, Long idMedecin, Long idPatient) {
        Medecin medecin = medecinRepository.findById(idMedecin).orElse(null);
        Patient patient = patientRepository.findById(idPatient).orElse(null);
        rdv.setMedecin(medecin);
        rdv.setPatient(patient);
        rendezVousRepository.save(rdv);
    }
}
