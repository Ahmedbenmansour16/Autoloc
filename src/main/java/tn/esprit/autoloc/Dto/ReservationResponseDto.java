package tn.esprit.autoloc.Dto;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

@Getter
@Setter
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private String nomClient;
    private String prenomClient;
    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;
}
