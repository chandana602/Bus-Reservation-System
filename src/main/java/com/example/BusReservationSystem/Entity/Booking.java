package com.example.BusReservationSystem.Entity;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate bookingDate;
    private Integer seatNumber;
    private String status;
    @ManyToOne
    @JoinColumn(name = "passengerId")
    private Passenger passenger;
    @ManyToOne
    @JoinColumn(name = "busId")
    private Bus bus;

}