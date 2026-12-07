package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.Dto.ReservationResponseDto;

public interface IReservationService {
    List<ReservationResponseDto> consulterReservations();
    List<ReservationResponseDto> consulterReservationsClient(Long idClient);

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
