package tn.esprit.boycott.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.boycott.entity.Chambre;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {



}
