package tn.esprit.foyer.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.models.Bloc;
import tn.esprit.foyer.models.Chambre;
import tn.esprit.foyer.models.TypeChambre;
import tn.esprit.foyer.repositories.BlocRepository;
import tn.esprit.foyer.repositories.ChambreRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
//@AllArgsConstructor


public class ChambreServiceImpl implements ChambreService{



//type1
    //private final ChambreRepository chambreRepository;

    //type2
    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private BlocRepository blocRepository;


    @Override
    public Chambre saveChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);

    }

    @Override
    public Chambre getChambreById(Long idChambre) {
        return null;
    }

    @Override
    public List<Chambre> getAllChambres() {
        return List.of();
    }
    public List<Chambre> getChambreParTypeChambre(TypeChambre typeChambre) {
        return chambreRepository.findAllByTypeC(typeChambre);
    }
    public Chambre findChambreByNumChambre(Long numeroChambre) {
        return chambreRepository.findChambreByNumeroChambre(numeroChambre);
    }
    public List<Chambre> getChambresParBloc(Long blocId) {
        Optional<Bloc> bloc = blocRepository.findById(blocId);
        if (bloc.isPresent()) {
            return chambreRepository.findByBloc(bloc.get());
        }
        return List.of(); // Retourne une liste vide si le bloc n'existe pas
    }



    public Long getNbChambresAvecReservationNonValideEtAnneeInferieure() {
        Date today = new Date();
        return chambreRepository.countChambresWithInvalidReservationsBefore(today);
    }

    @Override
    public Chambre affecterChambreABloc(Long num, Long idBloc) {
        Chambre chambre = chambreRepository.findById(num)
                .orElseThrow(() -> new RuntimeException("Chambre non trouvée avec le numéro : " + num));

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé avec l'id : " + idBloc));

        chambre.setBloc(bloc); // Lien entre la chambre et le bloc
        return chambreRepository.save(chambre);
    }

    @Override
    public void desaffecterChambreDeBloc(Long num, Long idBloc) {
        Chambre chambre = chambreRepository.findByNumeroChambre(num)
                .orElseThrow(() -> new RuntimeException("Chambre non trouvée avec le numéro : " + num));

        // Vérifie que la chambre est affectée à un bloc et compare les ID avec ==
        if (chambre.getBloc() == null || chambre.getBloc().getIdBloc() != idBloc) {
            throw new RuntimeException("Cette chambre n'est pas affectée au bloc avec ID : " + idBloc);
        }

        chambre.setBloc(null);
        chambreRepository.save(chambre);

    }


//  @Scheduled(fixedDelay = 10000)
//    public void fixedDelayMethod() {
//        log.info("Method with fixed delay");
//   }

//
//    @Scheduled(fixedRate = 60000)
//    public void fixedRateMethod() {
//        System.out.println("Method with fixed Rate");
//    }


//    @Scheduled(cron = "*/15 * * * * *" )
//    public void cronMethod() {
//        System.out.println("Method with cron expression");
//    }

///////////////////1
//    @Scheduled(cron = "0 * * * * *") // toutes les minutes
//    @Transactional
//
//    public void listeChambresParBloc() {
//        List<Bloc> blocs = blocRepository.findAll();
//
//        for (Bloc bloc : blocs) {
//            System.out.println("Bloc => " + bloc.getNomBloc() + " ayant une capacité " + bloc.getCapaciteBloc());
//
//            List<Chambre> chambres = bloc.getChambres();
//
//            if (chambres == null || chambres.isEmpty()) {
//                System.out.println("Pas de chambre disponible dans ce bloc");
//            } else {
//                System.out.println("La liste des chambres pour ce bloc:");
//                for (Chambre chambre : chambres) {
//                    System.out.println("NumChambre: " + chambre.getNumeroChambre() + " type: " + chambre.getTypeC());
//                }
//            }
//
//            System.out.println("******************************");
//        }
//    }



    /////////////2
//    @Scheduled(fixedRate = 300000) // toutes les 5 minutes
//    public void pourcentageChambreParTypeChambre() {
//        List<Chambre> chambres = chambreRepository.findAll();
//        int total = chambres.size();
//
//        System.out.println("Nombre total des chambre: " + total);
//
//        if (total == 0) {
//            for (TypeChambre type : TypeChambre.values()) {
//                System.out.println("Le pourcentage des chambres pour le type " + type + " est égale à 0.0");
//            }
//            return;
//        }
//
//        Map<TypeChambre, Long> grouped = chambres.stream()
//                .collect(Collectors.groupingBy(Chambre::getTypeC, Collectors.counting()));
//
//        for (TypeChambre type : TypeChambre.values()) {
//            double pourcentage = (grouped.getOrDefault(type, 0L) * 100.0) / total;
//            System.out.println("Le pourcentage des chambres pour le type " + type + " est égale à " + pourcentage);
//        }
//    }


    @Scheduled(cron = "* * * * * *") // Runs every 5 minutes
    @Transactional
    public void nbPlacesDisponibleParChambreAnneeEnCours() {
        int currentYear = LocalDate.now().getYear();
        List<Chambre> allChambres = chambreRepository.findAllWithReservationsForYear(currentYear);

        for (Chambre chambre : allChambres) {
            int capacity = getRoomCapacity(chambre.getTypeC());
            int occupiedPlaces = chambre.getReservations().size();
            int availablePlaces = capacity - occupiedPlaces;

            if (availablePlaces <= 0) {
                System.out.printf(": La chambre %s %d est complete%n",
                        chambre.getTypeC(), chambre.getNumeroChambre());
            } else {
                System.out.printf(": Le nombre de place disponible pour la chambre %s %d est %d%n",
                        chambre.getTypeC(), chambre.getNumeroChambre(), availablePlaces);
            }
        }
    }

    private int getRoomCapacity(TypeChambre type) {
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
            // Add other types if needed
        };
    }
}
