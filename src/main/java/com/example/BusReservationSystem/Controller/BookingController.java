package com.example.BusReservationSystem.Controller;
import com.example.BusReservationSystem.Entity.Booking;
import com.example.BusReservationSystem.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;
    @GetMapping("/fetch")
    public List<Booking> fetchdata() {
        return bookingService.fetchdata();
    }
    @GetMapping("/fetch/{id}")
    public Booking fetchdatabyid(@PathVariable Long id) {
        return bookingService.fetchdatabyid(id);
    }
    @PostMapping("/insert/{passengerid}/{busid}/{userid}")
    public Booking insertdata(@RequestBody Booking booking, @PathVariable Long passengerid, @PathVariable Long busId, @PathVariable Integer userid) {
        return bookingService.insertdata(booking, passengerid, busId, userid);
    }
    @PutMapping("/update/{id}")
    public Booking updatedata(@PathVariable Long id, @RequestBody Booking booking) {
        return bookingService.updatedata(id,booking);
    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id) {
        return bookingService.deletedata(id);
    }

    /*@GetMapping("/csrf")
    public CsrfToken csrf(HttpServletRequest httpServletRequest) {
        return (CsrfToken) httpServletRequest.getAttribute("_csrf");*/

}