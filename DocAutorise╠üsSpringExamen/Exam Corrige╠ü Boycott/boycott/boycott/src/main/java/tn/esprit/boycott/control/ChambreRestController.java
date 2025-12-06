package tn.esprit.boycott.control;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.boycott.entity.*;
import tn.esprit.boycott.service.IChambreService;

import java.util.Date;
import java.util.List;

@Tag(name = "Examen Boycott")
@RestController
@AllArgsConstructor
@RequestMapping("/boycott")
public class ChambreRestController {

    IChambreService chambreService;

    @PostMapping("/1-ajouter-utilisateur")
    public Utilisateur ajoutU(@RequestBody Utilisateur u) {
        Utilisateur utilisateur = chambreService.addUtilisateur(u);
        return utilisateur;
    }

    @PostMapping("/2-ajouter-produit")
    public Produit ajoutP(@RequestBody Produit p) {
        Produit produit = chambreService.addProduit(p);
        return produit;
    }

    @PutMapping("/3-affecter-produits-utilisateur/{email}/{noms-produits}")
    public void affecterProdUsr(@PathVariable("email") String email, @PathVariable("noms-produits") List<String> nomProduits) {
        chambreService.affecterProdAUser(nomProduits, email);
    }

    @GetMapping("/5-chercher-produit/{nom-produit}")
    public boolean retrieveChambre(@PathVariable("nom-produit") String n) {
        return chambreService.chercherProduit(n);
    }

    @GetMapping("/6-recuperer-utilisateurs/{nom-categorie}/{type-utilisateur}/{date}")
    public List<Utilisateur> recupUtilisateursParC(@PathVariable("nom-categorie") String nc,
                                                   @PathVariable("type-utilisateur") TypeUtilisateur tu,
                                                   @PathVariable("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date d) {
        return chambreService.recupererUtilisateursParCriteres(nc, d, tu);
    }

    @PutMapping("/8-desaffecter-categories-produit/{nom-categories}/{nom-produit}")
    public void desaffecterPC(@PathVariable("nom-categories") List<String> nomCategories, @PathVariable("nom-produit") String nomProduit) {
        chambreService.desAffecterCatDeProd(nomCategories, nomProduit);
    }

   /*@PostMapping("/5-ajout-U+P/{nom}")
    public Utilisateur ajoutUP(@RequestBody Utilisateur u, @PathVariable("nom") String n) {
        return chambreService.ajouterUserEtProdEtAffecterCat(u, n);
    }*/

    // ---------------------------------------



    // http://localhost:8089/boycott/chambre/retrieve-all-chambres
    /*@Operation(description = "Ce web service permet de récupérer toutes les chambres de la base de données")
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres() {
        List<Chambre> listChambres = chambreService.retrieveAllChambres();
        return listChambres;
    }
    // http://localhost:8089/boycott/chambre/retrieve-chambre/8
    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chId) {
        Chambre chambre = chambreService.retrieveChambre(chId);
        return chambre;
    }

    // http://localhost:8089/boycott/chambre/add-chambre
    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c) {
        Chambre chambre = chambreService.addChambre(c);
        return chambre;
    }

    // http://localhost:8089/boycott/chambre/remove-chambre/{chambre-id}
    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chId) {
        chambreService.removeChambre(chId);
    }

    // http://localhost:8089/boycott/chambre/modify-chambre
    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c) {
        Chambre chambre = chambreService.modifyChambre(c);
        return chambre;
    }
*/

}
