package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.entites.Client;
import tn.esprit.autoloc.entites.ReservationStatus;

public interface ClientRepository extends JpaRepository<Client,Long> {

    @Query("select c from Client c join c.reservations rs where rs.reservationStatus=?1 and c.licenseNumber=?2")
    Client findByLicenseNumberAndStatus(ReservationStatus reservationStatus, String licenseNumber);


}
