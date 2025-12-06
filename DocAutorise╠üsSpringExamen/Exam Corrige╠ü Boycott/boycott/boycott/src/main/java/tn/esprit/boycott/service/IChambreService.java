package tn.esprit.boycott.service;

import tn.esprit.boycott.entity.Chambre;
import tn.esprit.boycott.entity.Produit;
import tn.esprit.boycott.entity.TypeUtilisateur;
import tn.esprit.boycott.entity.Utilisateur;

import java.util.Date;
import java.util.List;

public interface IChambreService {


    Utilisateur addUtilisateur(Utilisateur u);
    Produit addProduit(Produit p);
    public boolean chercherProduit (String nomProduit);
    //public Utilisateur ajouterUserEtProdEtAffecterCat (Utilisateur u, String nomCategorie);
    public void affecterProdAUser(List<String> nomProuits, String email);
    public void desAffecterCatDeProd(List<String> nomCategories, String nomProuit);
    public List<Utilisateur> recupererUtilisateursParCriteres(String nomCategorie, Date d, TypeUtilisateur tu);
    public List<Chambre> retrieveAllChambres();
    public Chambre retrieveChambre(Long chambreId);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long chambreId);
    public Chambre modifyChambre(Chambre chambre);



    // Here we will add if any method calling keywords or JPQL




}
