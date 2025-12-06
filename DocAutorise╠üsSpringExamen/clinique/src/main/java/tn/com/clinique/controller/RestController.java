package tn.com.clinique.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.com.clinique.entities.Clinique;
import tn.com.clinique.entities.Medecin;
import tn.com.clinique.entities.RendezVous;
import tn.com.clinique.services.ICliniqueServiceImp;

@org.springframework.web.bind.annotation.RestController

@RequestMapping("/Clinique")
@AllArgsConstructor
public class RestController {
    ICliniqueServiceImp iCliniqueServiceImp;


    @PostMapping("/ajoutClinique")
    @ResponseBody
    public Clinique ajouterClinique(@RequestBody Clinique clinique) {
        return iCliniqueServiceImp.addClinique(clinique);
    }
    @PostMapping("/add_medecin/{cliniqueId}")
    public Medecin addMedecinAndAssignToClinique(@RequestBody Medecin medecin, @PathVariable("cliniqueId") Long cliniqueId) {
        return iCliniqueServiceImp.addMedecinAndAssignToClinique(medecin, cliniqueId);
    }
    @PostMapping("/addRDVAndAssignMedAndPatient/{idMedecin}/{idPatient}")
    public void addRDVAndAssignMedAndPatient(@RequestBody RendezVous rdv, @PathVariable("idMedecin") Long idMedecin,
                                             @PathVariable("idPatient") Long idPatient) {
        iCliniqueServiceImp.addRDVAndAssignMedAndPatient(rdv, idMedecin, idPatient);
    }
}
