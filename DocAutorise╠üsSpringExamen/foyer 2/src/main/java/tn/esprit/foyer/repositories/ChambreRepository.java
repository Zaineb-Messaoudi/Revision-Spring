package tn.esprit.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.models.Bloc;
import tn.esprit.foyer.models.Chambre;
import tn.esprit.foyer.models.TypeChambre;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    List<Chambre> findAllByTypeC(TypeChambre typeChambre);
    Chambre findChambreByNumeroChambre(Long numeroChambre);
    List<Chambre> findByBloc(Bloc bloc);
    @Query("SELECT COUNT(DISTINCT c) FROM Chambre c JOIN c.reservations r WHERE r.estValide = false AND r.anneeUniversitaire < :currentDate")
    Long countChambresWithInvalidReservationsBefore(@Param("currentDate") Date currentDate);
    Optional<Chambre> findByNumeroChambre(Long numeroChambre);

    @Query("SELECT DISTINCT c FROM Chambre c LEFT JOIN FETCH c.reservations r " +
            "WHERE YEAR(r.anneeUniversitaire) = :year OR r.anneeUniversitaire IS NULL")
    List<Chambre> findAllWithReservationsForYear(@Param("year") int year);
}
