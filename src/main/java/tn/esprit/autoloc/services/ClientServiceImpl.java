package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entites.Client;
import tn.esprit.autoloc.entites.ReservationStatus;
import tn.esprit.autoloc.repositories.ClientRepository;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {
private final ClientRepository clrep;
    @Override
    public Client getClientbyStatusAndLicense(ReservationStatus reservationStatus, String licenseNumber) {
        return clrep.findByLicenseNumberAndStatus(reservationStatus, licenseNumber);
    }
}
