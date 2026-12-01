package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

import java.util.List;

@Entity

public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgency;
    String name;
    String city;
    String adress;
    String phone;

    @OneToMany(mappedBy = "agency")
    List<Employee> employees;

    @OneToMany(mappedBy = "agency")
    List<Vehicle> vehicles;

}
