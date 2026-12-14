package tn.esprit.autolocapi.web.controller;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/reservations")
public class ReservationController {
    private final IReservationService reservationService;
    @PostMapping
    public Reservation ajouterReservation(@RequestBody Reservation reservation){
        return reservationService.ajouterReservation(reservation);
    }
    @PutMapping
    public Reservation modifierReservation(@RequestBody Reservation reservation){
        return reservationService.modifierReservation(reservation);
    }
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id){
        return reservationService.getReservationById(id);
    }
    @GetMapping
    public List<Reservation> getAllReservations(){
        return reservationService.getAllReservations();
    }
    @DeleteMapping("/{id}")
    public void SupprimerReservationById(@PathVariable Long id){
        reservationService.SupprimerReservationById(id);

    }
    @GetMapping("/datedebutapresdatedonnee/{date}")
    public List<Reservation> getReservationsDateDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateDebutApres(date);
    }

    @GetMapping("/datefinavantdatedonnee/{date}")
    public List<Reservation> getReservationsDateFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateFinAvant(date);
    }

    @GetMapping("/reservationparclient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/nombrereservationparclient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    @GetMapping("/dto")
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationService.getAllReservationsDto();
    }

    @GetMapping("/dto/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClientDto(@PathVariable Long idClient) {
        return reservationService.getReservationsByClientDto(idClient);
    }

}
