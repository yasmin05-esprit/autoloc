package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Maintenance {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idMaintenance;
    LocalDate startDate;
    LocalDate endDate;
    String description;

    @ManyToOne
    Vehicle vehicle;

}
