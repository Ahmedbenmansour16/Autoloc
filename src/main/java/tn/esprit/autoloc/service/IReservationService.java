package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation afficherReservationById(Long id);
    List<Reservation> afficherAllReservation();
    void supprimerReservation(Long id);
    List<Reservation> afficherReservationsDebutApres(LocalDate date);
    List<Reservation> afficherReservationsFinAvant(LocalDate date);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
}
