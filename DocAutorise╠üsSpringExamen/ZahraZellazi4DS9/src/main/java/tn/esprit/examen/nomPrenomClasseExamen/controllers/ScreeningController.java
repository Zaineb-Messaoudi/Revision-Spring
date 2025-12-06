package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Film;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Screening;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

@RequiredArgsConstructor
@RequestMapping("examen")
@RestController
public class ScreeningController {
    private final IServices services;
    @PostMapping("/addScreening")
    public Screening addScreening(@RequestBody Screening screening) {
        return  services.addScreening(screening);
    }
}
