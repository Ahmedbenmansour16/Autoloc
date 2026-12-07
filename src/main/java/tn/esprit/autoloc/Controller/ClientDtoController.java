package tn.esprit.autoloc.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientDtoController {
    private final IClientService clientService;

    @PostMapping
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.creerClient(dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto consulterClient(@PathVariable Long id) {
        return clientService.consulterClient(id);
    }
}
