package tn.esprit.examen.nomPrenomClasseExamen.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE)
@Entity
public class Screening {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long numScreening;
    private LocalDate ScreeningDate;
    private LocalTime LocalTime;
    private String venue ;

    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Attendee> attendees = new HashSet<>();

    @ManyToOne(cascade = CascadeType.ALL)
    Film film;
}
