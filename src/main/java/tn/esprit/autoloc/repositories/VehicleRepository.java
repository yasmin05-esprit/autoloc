package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleCategory;
import tn.esprit.autoloc.entites.VehicleStatus;

import java.math.BigDecimal;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
    Vehicle getVehicleByStatusAndEquipments_Label(VehicleStatus status,String label);

    @Query("select v from Vehicle v where v.category=?1 and v.dailyRate=?2 ")
    Vehicle getVehicleByCategoryAndDailyRate(VehicleCategory category, BigDecimal dailyRate);

}
