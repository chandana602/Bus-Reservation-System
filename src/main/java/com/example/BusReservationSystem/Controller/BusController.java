package com.example.BusReservationSystem.Controller;
import com.example.BusReservationSystem.Entity.Bus;
import com.example.BusReservationSystem.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    BusService busService;

    @GetMapping("/fetch")
    public List<Bus> fetchdata() {
        return busService.fetchdata();
    }

    @GetMapping("/fetch/{id}")
    public Bus fetchbyid(@PathVariable Long id) {
        return busService.fetchbyid(id);
    }

    @PostMapping("/insert")
    public Bus insertdata(@RequestBody Bus bus) {
        return busService.insertdata(bus);
    }

    @PutMapping("/update/{id}")
    public Bus updatedata(@PathVariable Long id, @RequestBody Bus bus) {
        return busService.updatedata(id, bus);
    }

    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id) {
        return busService.deletedata(id);
    }




}