package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.service.ReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController extends AbstractCrudController<Reservation> {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        super(reservationService);
        this.reservationService = reservationService;
    }

    @Override
    protected void beforeUpdate(Reservation existingEntity, Reservation incomingEntity) {
        StatutReservation nouveauStatut = incomingEntity.getStatut();
        if (nouveauStatut != null && nouveauStatut != existingEntity.getStatut()
                && !existingEntity.getStatut().autoriseTransitionVers(nouveauStatut)) {
            throw new IllegalStateException("Transition de statut interdite : "
                    + existingEntity.getStatut() + " vers " + nouveauStatut);
        }
    }

    @GetMapping("/par-client/{idClient}")
    @Operation(summary = "Réservations d'un client (JPQL)")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/statistiques/par-client")
    @Operation(summary = "Nombre de réservations par client (JPQL)")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    @GetMapping("/recherche/date-debut-apres")
    @Operation(summary = "Rechercher les réservations débutant après une date")
    public List<Reservation> findByDateDebutAfter(@RequestParam LocalDate date) {
        return reservationService.findByDateDebutAfter(date);
    }

    @GetMapping("/recherche/date-fin-avant")
    @Operation(summary = "Rechercher les réservations se terminant avant une date")
    public List<Reservation> findByDateFinBefore(@RequestParam LocalDate date) {
        return reservationService.findByDateFinBefore(date);
    }

    @PatchMapping("/{id}/statut")
    @Operation(summary = "Faire évoluer le statut d'une réservation")
    public Reservation changerStatut(@PathVariable Long id,
                                     @RequestParam StatutReservation statut) {
        return reservationService.changerStatut(id, statut);
    }
}
