package tn.esprit.boycott.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.boycott.entity.Etat;
import tn.esprit.boycott.entity.Produit;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    Produit findProduitByNomProduit(String nomP);
    List<Produit> findAllByEtat(Etat e);

}

