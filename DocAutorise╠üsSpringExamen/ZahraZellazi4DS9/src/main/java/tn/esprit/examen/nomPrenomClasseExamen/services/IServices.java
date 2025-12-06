package tn.esprit.examen.nomPrenomClasseExamen.services;

import tn.esprit.examen.nomPrenomClasseExamen.entities.Client;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Film;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Screening;

import java.util.List;

public interface IServices {
    Client add(Client client);
    //void test();
    Film addFilm(Film film);

    Screening addScreening(Screening screening);
    Screening getScreeningById(Long numScreening);

    Screening addScreeningAndAssignToFilm(Screening screening, String filmTitle);
}
