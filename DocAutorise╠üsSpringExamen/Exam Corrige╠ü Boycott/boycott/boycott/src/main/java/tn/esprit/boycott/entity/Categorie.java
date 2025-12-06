package tn.esprit.boycott.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String nomCategorie;

    @ManyToMany(mappedBy = "categories")
    @JsonIgnore
    @ToString.Exclude
    List<Produit> produits = new ArrayList<Produit>();

}
