package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.entites.Reservation;
import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleCategory;
import tn.esprit.autoloc.services.IVehiculeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicule")
@RequiredArgsConstructor
public class VehiculeController {
     private final IVehiculeService iVSer;

     @GetMapping("/findBy/{category}/{dailyrate}")
    Vehicle getVehicleByCategoryAndDailyRate(@PathVariable VehicleCategory category, @PathVariable BigDecimal dailyrate){
         return iVSer.getVCategoryAndDailyrate(category , dailyrate);
     }
}
