package tn.esprit.autoloc.entites;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idClient;
    String name;
    String firstName;
    String phone;
    String licenseNumber;
    LocalDate registerDate;
    String email;

    @OneToMany(mappedBy = "client")
            @JsonIgnore
    List<Reservation> reservations;

}
