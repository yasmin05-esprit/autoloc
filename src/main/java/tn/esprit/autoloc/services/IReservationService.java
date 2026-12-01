package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entites.Reservation;
import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleStatus;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    void deleteReservation(long idReservation);
    Reservation findReservationById(long idReservation);
    List<Reservation> getListReservation();
    List<Reservation> addListReservation(List<Reservation> rList);
    Reservation getReservationByDate(LocalDate startDate) ;
    List<Reservation> getR(LocalDate startDate,LocalDate endDate) ;
    Reservation assign (Reservation r);
}
