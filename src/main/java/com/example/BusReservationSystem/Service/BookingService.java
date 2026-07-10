package com.example.BusReservationSystem.Service;

import com.example.BusReservationSystem.Entity.Booking;
import com.example.BusReservationSystem.Entity.Bus;
import com.example.BusReservationSystem.Entity.Passenger;
import com.example.BusReservationSystem.Repo.BookingRepo;
import com.example.BusReservationSystem.Repo.BusRepo;
import com.example.BusReservationSystem.Repo.PassengerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {
    @Autowired
    BookingRepo bookingRepo;
    @Autowired
    private PassengerRepo passengerRepo;
    @Autowired
    private BusRepo busRepo;
    public List<Booking> fetchdata() {
        return bookingRepo.findAll();
    }
    public Booking fetchdatabyid(Long bookingId) {
        return bookingRepo.findById(bookingId).orElse(null);
    }
    public Booking insertdata(Booking booking, Long passengerid, Long busId, Integer userid) {
        Passenger p = passengerRepo.findById(passengerid).orElse(null);
        booking.setPassenger(p);
        Bus b = busRepo.findById(busId).orElse(null);
        booking.setBus(b);
        return bookingRepo.save(booking);
    }
    public Booking updatedata(Long bookingId, Booking booking1) {
        Booking bo = bookingRepo.findById(bookingId).orElse(null);
        bo.setBookingDate(booking1.getBookingDate());
        bo.setSeatNumber(booking1.getSeatNumber());
        bo.setStatus(booking1.getStatus());
        Passenger p = passengerRepo.findById(booking1.getPassenger().getPassengerid()).orElse(null);
        Bus b = busRepo.findById(booking1.getBus().getBusId()).orElse(null);
        bo.setBus(b);
        return bookingRepo.save(bo);
    }
    public String deletedata(Long bookingId) {
        bookingRepo.deleteById(bookingId);
        return "Data deleted successfully";
    }
}