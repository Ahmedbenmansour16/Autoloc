package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Dto.ReservationResponseDto;
import tn.esprit.autoloc.mapper.ReservationMapper;
@Service
@AllArgsConstructor
public class IReservationServiceImp implements IReservationService{
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> consulterReservations() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> consulterReservationsClient(Long idClient) {
        return reservationMapper.toResponseDtoList(
                reservationRepository.getReservationsByClient(idClient));
    }
    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation afficherReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> afficherAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);
    }
    @Override
    public List<Reservation> afficherReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }
    @Override
    public List<Reservation> afficherReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }
    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }
}
