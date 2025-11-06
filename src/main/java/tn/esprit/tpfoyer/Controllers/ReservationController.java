package tn.esprit.tpfoyer.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Reservation;
import tn.esprit.tpfoyer.Services.ReservationServices;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {
@Autowired
    private  ReservationServices reservationService;

    @PostMapping("/add")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @GetMapping("/all")
    public List<Reservation> afficherToutesLesReservations() {
        return reservationService.afficherToutesLesReservations();
    }

    @GetMapping("/{id}")
    public Reservation afficherReservationParId(@PathVariable Long id) {
        return reservationService.afficherReservationParId(id);
    }

    @PutMapping("/update")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }
}
