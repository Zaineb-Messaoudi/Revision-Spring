package tn.esprit.examen.nomPrenomClasseExamen.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.IClientRepository;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.IFilmRepository;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.IScreeningRepository;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class ServicesImpl implements IServices {

    private final IClientRepository clientRepository;
    private final IFilmRepository filmRepository ;
    private final IScreeningRepository screeningRepository ;
    @Override
    public Client add(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Film addFilm(Film film) {
        return filmRepository.save(film);
    }
    @Override
    public Screening addScreening(Screening screening) {
        return screeningRepository.save(screening);
    }

    @Override
    public Screening getScreeningById(Long numScreening) {
        return null;
    }

    @Override
    public Screening addScreeningAndAssignToFilm(Screening screening, String filmTitle) {
        return null;
    }


//    @Scheduled(cron = "/60 * * * * *") // toutes les minutes
//    @Transactional
//
//    public void listeFilmParScreening() {
//       List<Film> blocs = filmRepository.findAll();
//
//       for (Screening screening : screenings) {
//           System.out.println("Screening => " + screening.getNumScreening() + " ayant comme venue " + screening.getVenue());
//
//           List<Film> films = screening.getScreening();
//
//          if (films == null || films.isEmpty()) {
//              System.out.println("Pas de film disponible dans ce screening");
//           } else {
//               System.out.println("La liste des chambres pour ce bloc:");
//                for (Screening chambre : screening) {
//                    System.out.println("NumChambre: " + chambre.getnumFilm());
//               }
//           }
//
//           System.out.println("******************************");
//        }
//   }
//    @Override
//    public Screening getScreeningById(Long numScreening) {
//        return null;
//    }


//    @Override
//    @Transactional
//
//    public Screening addScreeningAndAssignToFilm(Screening screening, String filmTitle) {
//       Screening screening = screeningRepository.findById(numScreening)
//               .orElseThrow(() -> new RuntimeException("Screening non trouvée avec le numéro : " + numScreening));
//        Film bloc = filmRepository.findById(numFilm)
//                .orElseThrow(() -> new RuntimeException("Film non trouvé avec l'id : " + numFilm));
//        screening.setFilm(film); // Lien entre la chambre et le bloc
//        return screeningRepository.save(screening);
//
//    }


//   @Scheduled(cron = "*/15 * * * * *")
//    @Override
//    public void test() {
//        log.info("testing");
//    }
}
