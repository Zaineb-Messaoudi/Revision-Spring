package tn.com.clinique.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRDV ;
    @Temporal(TemporalType.DATE)

    private Date date ;
    private String remarque ;

    @ManyToOne
    private Medecin medecin ;
    @ManyToOne
    private Patient patient ;


}
