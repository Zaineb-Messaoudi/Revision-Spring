package tn.esprit.boycott.entity;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String email;

    Date dateInscri;

    @Enumerated(EnumType.STRING)
    TypeUtilisateur typeUtilisateur;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    List<Produit> produits = new ArrayList<Produit>();


}
