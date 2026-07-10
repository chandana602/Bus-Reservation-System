package com.example.BusReservationSystem.Controller;
import com.example.BusReservationSystem.Entity.Passenger;
import com.example.BusReservationSystem.Service.PassengerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController
@RequestMapping("/passenger")
public class PassengerController {


        @Autowired
        PassengerService passengerService;

        @GetMapping("/fetch")
        public List<Passenger> fetchdata() {
            return passengerService.fetchdata();
        }

        @GetMapping("/fetch/{id}")
        public Passenger fetchdatabyid(@PathVariable Long id) {
            return passengerService.fetchdatabyid(id);
        }

        @PostMapping("/insert")
        public Passenger insertdata(@RequestBody Passenger passenger) {
            return passengerService.insertdata(passenger);
        }

        @PutMapping("/update/{id}")
        public Passenger updatedata(@PathVariable Long id, @RequestBody Passenger passenger) {
            return passengerService.updatedata(id, passenger);
        }

        @DeleteMapping("/delete/{id}")
        public String deletedata(@PathVariable Long id) {
            return passengerService.deletedata(id);
        }

        //@GetMapping("/csrf")
        //public CsrfToken csrf(HttpServletRequest httpServletRequest) {
            //return (CsrfToken) httpServletRequest.getAttribute("_csrf");
}


