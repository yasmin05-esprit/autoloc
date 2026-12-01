package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entites.Vehicle;
import tn.esprit.autoloc.entites.VehicleCategory;
import tn.esprit.autoloc.entites.VehicleStatus;

import java.math.BigDecimal;

public interface IVehiculeService {
    Vehicle getV(VehicleStatus status, String Label);
    Vehicle getVCategoryAndDailyrate(VehicleCategory category, BigDecimal dailyRate);
}
