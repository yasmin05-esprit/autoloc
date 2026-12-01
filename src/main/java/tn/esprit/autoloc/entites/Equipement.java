package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Equipement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idEquipement;
    String label;

    @ManyToMany(mappedBy = "equipments")
    List<Vehicle> vehicles;

}
