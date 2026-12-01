package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entites.Reservation;
import tn.esprit.autoloc.services.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService ires;

    @PostMapping("/addReservation")
    Reservation addReservation(@RequestBody Reservation r){
        return ires.addReservation(r);
    }

    @PutMapping("/updateReservation")
    Reservation updateReservation(@RequestBody Reservation r){
        return ires.updateReservation(r);
    }

    @DeleteMapping("/deleteReservation/{idReservation}")
    void deleteReservation(@PathVariable long idReservation){
        ires.deleteReservation(idReservation);
    }

    @GetMapping("/findReservation/{idReservation}")
    Reservation findReservationById(@PathVariable long idReservation){
        return ires.findReservationById(idReservation);
    }
    @GetMapping("/getListReservation")
    List<Reservation> getListReservation(){
        return ires.getListReservation();
    }
    @PostMapping ("/addListReservation")
    List<Reservation> addListReservation( @RequestBody List<Reservation> rList){
        return ires.addListReservation(rList);
    }
    @GetMapping("/findByDate/{d}")
    Reservation getReservationByDate(@PathVariable LocalDate d){
        return ires.getReservationByDate(d);

    }
    @GetMapping("/findByBetween/{startD}/{endD}")
    List<Reservation> getReservationByBetween(@PathVariable LocalDate startD, @PathVariable LocalDate endD){
        return ires.getR(startD, endD);
    }

    @PostMapping("/assign")
    public Reservation assign(@RequestBody Reservation r) {
        return ires.assign(r);
    }
}
