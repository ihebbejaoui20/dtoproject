package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Reservation;
import java.util.List;

public interface ReservationServices {
    Reservation ajouterReservation(Reservation reservation);
    List<Reservation> afficherToutesLesReservations();
    Reservation afficherReservationParId(Long id);
    Reservation modifierReservation(Reservation reservation);
    void supprimerReservation(Long id);
}
