package com.example.BusReservationSystem;
import com.example.BusReservationSystem.Entity.Booking;
import com.example.BusReservationSystem.Entity.Bus;
import com.example.BusReservationSystem.Entity.Passenger;
import com.example.BusReservationSystem.Repo.BookingRepo;
import com.example.BusReservationSystem.Repo.BusRepo;
import com.example.BusReservationSystem.Repo.PassengerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.time.LocalDate;
import java.time.LocalDateTime;
@SpringBootApplication
public class BusReservationSystemApplication implements CommandLineRunner {

    @Autowired
    PassengerRepo passengerRepo;

    @Autowired
    BusRepo busRepo;

    @Autowired
    BookingRepo bookingRepo;

	public static void main(String[] args) {
		SpringApplication.run(BusReservationSystemApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        /*Passenger p3=new Passenger();
        p3.setName("Rahul");
        p3.setAge(21L);
        p3.setGender("Male");
        p3.setAddress("Bangalore");
        p3.setEmail("rahul@gmail.com");
        p3.setPhone("6364374766");
        passengerRepo.save(p3);


        Bus b3 = new Bus();
        b3.setBusNumber("KA03EF9012");
        b3.setBusName("SRS Travels");
        b3.setSource("Mangalore");
        b3.setDestination("Bangalore");
        b3.setDepartureTime(LocalDateTime.of(2026, 6, 29, 22, 0));
        b3.setArrivalTime(LocalDateTime.of(2026, 6, 30, 6, 0));
        b3.setTotalSeats(45);
        b3.setAvailableSeats(45);
        b3.setAmount(700);
        busRepo.save(b3);

        Passenger p3 = passengerRepo.findById(3L).orElseThrow();
        Bus b3 = busRepo.findById(3L).orElseThrow();
        Booking book3 = new Booking();
        book3.setBookingDate(LocalDate.now());
        book3.setSeatNumber(1);
        book3.setStatus("CANCELLED");
        book3.setPassenger(p3);
        book3.setBus(b3);
        bookingRepo.save(book3);*/

    }
}
