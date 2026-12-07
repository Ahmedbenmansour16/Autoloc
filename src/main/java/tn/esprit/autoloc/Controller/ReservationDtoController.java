package tn.esprit.autoloc.Controller;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Dto.ReservationResponseDto;
import tn.esprit.autoloc.service.IReservationService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/reservations")
public class ReservationDtoController {
    private final IReservationService reservationService;

    @GetMapping
    public List<ReservationResponseDto> consulterReservations() {
        return reservationService.consulterReservations();
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> consulterReservationsClient(@PathVariable Long idClient) {
        return reservationService.consulterReservationsClient(idClient);
    }
}
