package tn.esprit.autoloc.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Dto.ReservationResponseDto;
import tn.esprit.autoloc.domain.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(target = "nomClient", source = "client.nom")
    @Mapping(target = "prenomClient", source = "client.prenom")
    @Mapping(target = "marqueVehicule", source = "vehicule.marque")
    @Mapping(target = "modeleVehicule", source = "vehicule.modele")
    @Mapping(target = "immatriculationVehicule", source = "vehicule.immatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);

    List<ReservationResponseDto> toResponseDtoList(List<Reservation> reservations);
}
