package tn.esprit.autoloc.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Cascade;

import java.time.LocalDate;
@Setter
@Getter
@Entity


public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idReservation  ;
    @Column(unique = true)
    LocalDate startDate ;
    LocalDate endDate ;
    @Enumerated(value = EnumType.STRING)
    ReservationStatus reservationStatus ;

    public Reservation(Long idReservation, LocalDate startDate, LocalDate endDate, ReservationStatus reservationStatus) {
        this.idReservation = idReservation;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reservationStatus = reservationStatus;
    }

    public Reservation() {
    }
    @ManyToOne
    Vehicle vehicle;
    @ManyToOne(cascade = CascadeType.ALL)
    Client client;

    @OneToOne
    Contract contract;
}
