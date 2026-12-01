package tn.esprit.autoloc.services;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entites.Client;
import tn.esprit.autoloc.entites.ReservationStatus;


public interface IClientService {
    Client getClientbyStatusAndLicense(ReservationStatus reservationStatus, String licenseNumber);
}
