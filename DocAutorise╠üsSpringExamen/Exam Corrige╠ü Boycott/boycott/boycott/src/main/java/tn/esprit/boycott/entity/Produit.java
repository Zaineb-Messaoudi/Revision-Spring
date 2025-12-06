package tn.esprit.boycott.entity;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String nomProduit;

    @Enumerated(EnumType.STRING)
    Etat etat;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    List<Categorie> categories = new ArrayList<Categorie>();
    // new HashSet pour les


}
