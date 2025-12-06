package tn.com.clinique.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idPatient ;
    private String nomPatient ;
    private int telephone ;
    private int idRDV ;
    @Temporal(TemporalType.DATE)

    private Date dateNaissance ;
    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private Set<RendezVous> rendezVous;
}



