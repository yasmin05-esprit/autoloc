package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entites.Client;
import tn.esprit.autoloc.entites.Reservation;
import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleStatus;
import tn.esprit.autoloc.repositories.ClientRepository;
import tn.esprit.autoloc.repositories.ReservationRepository;
import tn.esprit.autoloc.repositories.VehicleRepository;

import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor

public class ReservationServiceImpl implements IReservationService{

    private final ReservationRepository resRep;

    @Override
    public Reservation addReservation(Reservation r) {
        // System.out.println("adding reservation");
        //System.out.println("start"+System.currentTimeMillis());
        Reservation res = resRep.save(r);
        if(res.getEndDate()== null){
            throw new RuntimeException("Reservation end date is null");
        }
        //System.out.println("end"+System.currentTimeMillis());
        return res;
    }

    @Override
    public Reservation updateReservation(Reservation r) {
        return resRep.save(r);
    }

    @Override
    public void deleteReservation(long idReservation) {
        resRep.deleteById( idReservation);
    }

    @Override
    public Reservation findReservationById(long idReservation) {
        return resRep.findById( idReservation).orElse(null);
    }

    @Override
    public List<Reservation> getListReservation() {
        return resRep.findAll();
    }

    @Override
    public List<Reservation> addListReservation(List<Reservation> rList) {
        return resRep.saveAll(rList);
    }

    @Override
    public Reservation getReservationByDate(LocalDate startDate) {
        return resRep.findByStartDate(startDate);
    }

    @Override
    public List<Reservation> getR(LocalDate startDate, LocalDate endDate) {
        return resRep.findByStartDateBetween(startDate,endDate);
    }

    @Override
    public Reservation assign(Reservation r) {
    Reservation ress = resRep.save(r);
        Client c = ress.getClient();
        ress.setClient(c);
        resRep.save(ress);
        return ress;
    }


}
