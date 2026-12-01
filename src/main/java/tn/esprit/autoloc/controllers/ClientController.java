package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.entites.Client;
import tn.esprit.autoloc.entites.Reservation;
import tn.esprit.autoloc.entites.ReservationStatus;
import tn.esprit.autoloc.services.IClientService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {
 private final IClientService clientService;
    @GetMapping("/findBystatusandlicense/{reservationStatus}/{licenseNumber}")
    Client findByStatusAndLicense(ReservationStatus reservationStatus, String licenseNumber) {
    return clientService.getClientbyStatusAndLicense(reservationStatus, licenseNumber);
    }
}
