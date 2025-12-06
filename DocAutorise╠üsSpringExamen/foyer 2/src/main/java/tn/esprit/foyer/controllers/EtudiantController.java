package tn.esprit.foyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.foyer.services.EtudiantService;

import java.util.List;
@Service
@RestController
@RequestMapping("/etudiants")
public class EtudiantController {
    @Autowired
    private EtudiantService etudiantService;
    @GetMapping("/noms-reservation-valide")
    public ResponseEntity<List<String>> getNomsEtudiantsAvecReservationValide() {
        List<String> noms = etudiantService.getNomsEtudiantsAvecReservationValideAnneeCourante();
        return ResponseEntity.ok(noms);
    }
}
