package tn.esprit.foyer.controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.models.Chambre;
import tn.esprit.foyer.models.TypeChambre;
import tn.esprit.foyer.repositories.ChambreRepository;
import tn.esprit.foyer.services.ChambreService;
import tn.esprit.foyer.services.ChambreServiceImpl;

import java.util.List;
@Tag(name = "Gestion Chambre")
@RestController
@RequestMapping("/chambres")
//@AllArgsConstructor
public class ChambreController {
    private final ChambreService chambreService;
    private final ChambreServiceImpl chambreServiceImpl;

    public ChambreController(ChambreService chambreService, ChambreServiceImpl chambreServiceImpl) {
        this.chambreService = chambreService;
        this.chambreServiceImpl = chambreServiceImpl;
    } 


    @PostMapping("/ajouterChambre")
    public Chambre createChambre(@RequestBody Chambre chambre) {
        return chambreService.saveChambre(chambre);
    }
    @DeleteMapping("/deleteChambre/{idChambre}")
    public void deleteChambre(@PathVariable Long idChambre) {
        chambreService.deleteChambre(idChambre);
    }
    @Operation(description = "récupérer toutes les chambres de la base de données")
    @GetMapping("/getById/{idChambre}")
    public Chambre getChambreById(@PathVariable Long idChambre) {
        return chambreService.getChambreById(idChambre);
    }
    @GetMapping
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();

    }

    @PutMapping("/updateChambre/{idChambre}")
    public Chambre updateChambre(@PathVariable Long idChambre, @RequestBody Chambre chambre) {
        //chambre.setIdChambre(idChambre);
        return chambreService.saveChambre(chambre);
    }

    @GetMapping("/type/{typeChambre}")
    public List<Chambre> getChambreByType(@PathVariable TypeChambre typeChambre) {
        return chambreServiceImpl.getChambreParTypeChambre(typeChambre);
    }
    @GetMapping("/numero/{numeroChambre}")
    public Chambre findChambreByNumeroChambre(@PathVariable Long numeroChambre) {
        return chambreServiceImpl.findChambreByNumChambre(numeroChambre);
    }
    @GetMapping("/bloc/{blocId}")
    public List<Chambre> getChambresParBloc(@PathVariable Long blocId) {
        return chambreServiceImpl.getChambresParBloc(blocId);
    }



    @GetMapping("/count-non-valid-old-reservations")
    public ResponseEntity<Long> getChambresWithInvalidOldReservations() {
        Long count = chambreService.getNbChambresAvecReservationNonValideEtAnneeInferieure();
        return ResponseEntity.ok(count);
    }
    @PutMapping("/affecter/{num}/{idBloc}")
    public Chambre affecterChambreABloc(@PathVariable Long num, @PathVariable Long idBloc) {
        return chambreService.affecterChambreABloc(num, idBloc);
    }


    @PutMapping("/desaffecter")
    public void desaffecterChambreDeBloc(@RequestParam Long numero, @RequestParam Long idBloc) {
        chambreService.desaffecterChambreDeBloc(numero, idBloc);
    }

}
