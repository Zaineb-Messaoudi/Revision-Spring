package tn.esprit.foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.models.Bloc;
import tn.esprit.foyer.models.Chambre;

@Repository
public interface BlocRepository extends JpaRepository<Bloc,Long> {
    Long IdBloc(long idBloc);

    Long idBloc(long idBloc);
}
