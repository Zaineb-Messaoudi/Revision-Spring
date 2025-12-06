package tn.esprit.foyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.models.Foyer;
import tn.esprit.foyer.services.FoyerService;

import java.util.List;
@RestController
@RequestMapping("/foyers")
@Service
public class FoyerController {
    @Autowired
    private FoyerService foyerService;

    @PostMapping("/by-chambres")
    public List<Foyer> getFoyersByNumeroChambres(@RequestParam  List<Long> numeros) {
        return foyerService.getFoyersByNumeroChambres(numeros);
    }

    //////////
    @PostMapping("/ajouterFoyerAvecBlocs")
    public Foyer ajouterFoyer(@RequestBody Foyer foyer) {
        return foyerService.ajouterFoyerAvecBlocsAssociés(foyer);
    }
}
