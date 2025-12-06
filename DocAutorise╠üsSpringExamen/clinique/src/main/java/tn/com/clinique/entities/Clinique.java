package tn.com.clinique.entities;

import jakarta.persistence.*;
import lombok.*;


import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Clinique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private   long idClinique ;
    private String nomClinique ;
    private String adresse ;
    private int telephone ;
    @ManyToMany
    private Set<Medecin> medecins ;

}
