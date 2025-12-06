package tn.esprit.examen.nomPrenomClasseExamen.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE)
@Entity
public class Attendee {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long numAttendee;
    private String fullName;
    private String profession ;

    @Enumerated(EnumType.STRING)
    private AttendeeType attendeeType;
    @ManyToMany(mappedBy="attendees", cascade = CascadeType.ALL)
    private Set<Screening> screenings = new HashSet<>();


}
