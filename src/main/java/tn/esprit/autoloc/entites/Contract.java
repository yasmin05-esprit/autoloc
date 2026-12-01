package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idContract;
    LocalDate signatureDate;
    BigDecimal totalAmount;
    boolean valid;


    @OneToOne(mappedBy = "contract")
    Reservation reservation;

    @OneToMany(mappedBy = "contract")
    List<Payment> payments;

}
