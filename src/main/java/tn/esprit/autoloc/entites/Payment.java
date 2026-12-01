package tn.esprit.autoloc.entites;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idPayment;
    BigDecimal amount;
    LocalDate paymentDate;
    PaymentMethod paymentMethod;


    @ManyToOne
    Contract contract;


}
