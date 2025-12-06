package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.foyer.models.Reservation;
import tn.esprit.foyer.services.ReservationService;
@Tag(name = "Gestion Reservation")
@RestController
@RequestMapping
public class ReservationController {
    @Autowired
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/ajouterReservationAvecEtudiant")
    public Reservation ajouterReservationAvecEtudiant
            (@RequestBody Reservation reservation) {
        return reservationService.ajouterReservationAvecEtudiant
                (reservation);
    }
}
