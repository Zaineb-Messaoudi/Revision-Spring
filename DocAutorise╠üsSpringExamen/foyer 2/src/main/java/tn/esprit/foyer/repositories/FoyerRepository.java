package tn.esprit.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.models.Chambre;
import tn.esprit.foyer.models.Foyer;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer,Long> {
    @Query("SELECT DISTINCT b.foyer FROM Chambre c JOIN c.bloc b WHERE c.numeroChambre IN :numeros")
    List<Foyer> findFoyersByChambreNumeros(@Param("numeros") List<Long> numeros);
}
