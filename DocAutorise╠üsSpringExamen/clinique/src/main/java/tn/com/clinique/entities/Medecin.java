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
public class Medecin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idMedecin ;
    private String nomMedecin ;
    @Enumerated(EnumType.STRING)

    private Specialite specialite ;
    private  int telephone ;
    private int prixConsultation ;

    @ManyToMany(mappedBy = "medecins")
    private Set<Clinique> cliniques;

    @OneToMany(mappedBy = "medecin")
    private Set<RendezVous> rendezVous ;




}
