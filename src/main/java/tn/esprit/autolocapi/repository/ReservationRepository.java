package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findByDateDebutAfter(LocalDate dateDebut);

    List<Reservation> findByDateFinBefore(LocalDate dateFin);

    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> findReservationsByClientId(@Param("idClient") Long idClient);

    @Query("SELECT r.client.idClient, r.client.nom, r.client.prenom, COUNT(r) FROM Reservation r GROUP BY r.client.idClient, r.client.nom, r.client.prenom")
    List<Object[]> countReservationsByClient();
}
