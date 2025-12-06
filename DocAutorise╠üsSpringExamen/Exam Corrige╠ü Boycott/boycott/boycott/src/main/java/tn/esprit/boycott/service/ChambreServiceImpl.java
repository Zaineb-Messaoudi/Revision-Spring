package tn.esprit.boycott.service;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.boycott.entity.*;
import tn.esprit.boycott.repository.CategorieRepository;
import tn.esprit.boycott.repository.ChambreRepository;
import tn.esprit.boycott.repository.ProduitRepository;
import tn.esprit.boycott.repository.UtilisateurRepository;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ChambreServiceImpl implements IChambreService {

    ChambreRepository chambreRepository;
    UtilisateurRepository utilisateurRepository;
    ProduitRepository produitRepository;
    CategorieRepository categorieRepository;

    // Question 1 :
    public Utilisateur addUtilisateur(Utilisateur u) {
        Utilisateur utilisateur = utilisateurRepository.save(u);
        return utilisateur;
    }

    // Question 2 :
    public Produit addProduit(Produit p) {
        Produit produit = produitRepository.save(p);
        return produit;
    }

    // Question 3 :
    public void affecterProdAUser(List<String> nomProuits, String email)
    {
        Utilisateur u = utilisateurRepository.findUtilisateurByEmail(email);

        for (String np: nomProuits)
        {
            Produit produit = produitRepository.findProduitByNomProduit(np);
            u.getProduits().add(produit);
        }
        utilisateurRepository.save(u);
    }

    // Question 4 : AOP

    // Question 5 :
    public boolean chercherProduit(String nomProduit) {

        Produit produit = produitRepository.findProduitByNomProduit(nomProduit);
        if (produit!=null && produit.getEtat()== Etat.BOYCOTT)
            return true;
        return false;

    }

    /*public Utilisateur ajouterUserEtProdEtAffecterCat(Utilisateur u, String nomCategorie) {

        log.info("nomCategorie : " + nomCategorie);
        Categorie categorie = categorieRepository.findCategorieByNom(nomCategorie);
        log.info("Categorie : " + categorie);
        log.info("Produit : " + u.getProduits().get(0));
        u.getProduits().get(0).getCategories().add(categorie);
        utilisateurRepository.save(u);
        return u;
    }*/


    // Question 6 :
    public List<Utilisateur> recupererUtilisateursParCriteres(String nomC, Date d, TypeUtilisateur tu) {
        return utilisateurRepository.recupUtilisateursParCategorieDateType(nomC, tu, d);
    }


    // Question 7 :
     @Scheduled(fixedDelay = 40000)
    public void afficherEtMettreAJourProduits ()
    {

        List<Utilisateur> utilisateurs = utilisateurRepository.findUtilisateursByTypeUtilisateur(TypeUtilisateur.ADMIN);

        for (Utilisateur u : utilisateurs)
        {

            for (Produit p : u.getProduits())
            {
                p.setEtat(Etat.BOYCOTT);
                produitRepository.save(p);
            }
        }

        List<Produit> lpboycott = produitRepository.findAll();

        for (Produit p: lpboycott)
        {
            log.info("Produit : " + p);

        }

    }

    // Question 8 :
    public void desAffecterCatDeProd(List<String> nomCategories, String nomProduit) {

        Produit produit = produitRepository.findProduitByNomProduit(nomProduit);

        for ( String nc : nomCategories) {
            Categorie categorie = categorieRepository.findCategorieByNomCategorie(nc);
            produit.getCategories().remove(categorie);
        }

        produitRepository.save(produit);

    }


    //@Scheduled(cron = "0/15 * * * * *")
    // @Scheduled(fixedDelay = 10000) // 10000 millisecondes
    public List<Chambre> retrieveAllChambres() {
        List<Chambre> listC = chambreRepository.findAll();
        log.info("nombre total des chambres : " + listC.size());
       for (Chambre c: listC) {
           log.info("chambre : " + c);
       }
        return listC;
    }

    public Chambre retrieveChambre(Long chambreId) {
        Chambre c = chambreRepository.findById(chambreId).get();
        return c;
    }

    public Chambre addChambre(Chambre c) {
        Chambre chambre = chambreRepository.save(c);
        return chambre;
    }

    public Chambre modifyChambre(Chambre chambre) {
        Chambre c = chambreRepository.save(chambre);
        return c;
    }

    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);
    }

}
