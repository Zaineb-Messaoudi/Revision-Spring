package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Client;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Film;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.IFilmRepository;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

@RequiredArgsConstructor
@RequestMapping("examen")
@RestController
public class FilmController {
    private final IServices services;


    @PostMapping("/addFilm")
    public Film addFilm(@RequestBody Film film){
        return  services.addFilm(film);
    }

}
