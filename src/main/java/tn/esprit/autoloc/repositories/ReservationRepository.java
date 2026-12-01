package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.entites.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Reservation findByStartDate(LocalDate startDate);

    List<Reservation> findByStartDateBetween(LocalDate startDate, LocalDate endDate );

    @Query ("select r from Reservation r where r.client.email=?1")
    Reservation findByClientEmail(String email);

}
