package tn.esprit.autoloc.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long vehicleId;
    String registrationNumber;
    String make;
    String model;
    VehicleCategory category;
    BigDecimal dailyRate;
    VehicleStatus status;

    @ManyToOne
    Agency agency;

    @OneToMany(mappedBy = "vehicle")
    List<Maintenance> maintenances;

    @OneToMany(mappedBy = "vehicle")
    List<Reservation> reservations;

    @ManyToMany
    List<Equipement> equipments;


}
