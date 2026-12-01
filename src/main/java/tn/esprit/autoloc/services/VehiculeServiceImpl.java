package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleCategory;
import tn.esprit.autoloc.entites.VehicleStatus;
import tn.esprit.autoloc.repositories.VehicleRepository;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService  {

    private final VehicleRepository vehRepo;

    @Override
    public Vehicle getVCategoryAndDailyrate(VehicleCategory category, BigDecimal dailyRate) {
        return vehRepo.getVehicleByCategoryAndDailyRate(category,dailyRate);
    }
    @Override
    public Vehicle getV(VehicleStatus status, String Label) {
        return vehRepo.getVehicleByStatusAndEquipments_Label(status,Label);
    }
}
