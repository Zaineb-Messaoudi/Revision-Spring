package tn.esprit.boycott.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.boycott.entity.TypeUtilisateur;
import tn.esprit.boycott.entity.Utilisateur;

import java.util.Date;
import java.util.List;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    @Query("SELECT u FROM Utilisateur u " +
            "INNER JOIN u.produits p " +
            "INNER JOIN p.categories c " +
            "WHERE u.dateInscri >=:d " +
            "AND u.typeUtilisateur =:tu " +
            "AND c.nomCategorie=:nomCategorie ")
    List<Utilisateur> recupUtilisateursParCategorieDateType(String nomCategorie, TypeUtilisateur tu, Date d);

    Utilisateur findUtilisateurByEmail(String email);

    List<Utilisateur> findUtilisateursByTypeUtilisateur(TypeUtilisateur tu);


}
