package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idEmployee;
    String name;
    String firstName;
    EmployeeRole role;

    @ManyToOne
    Agency agency;
}
