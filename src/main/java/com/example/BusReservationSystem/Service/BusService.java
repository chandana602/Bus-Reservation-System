package com.example.BusReservationSystem.Service;
import com.example.BusReservationSystem.Entity.Bus;
import com.example.BusReservationSystem.Repo.BusRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusService {
    @Autowired
    BusRepo busRepo;
    public List<Bus> fetchdata() {
        return busRepo.findAll();
    }
    public Bus fetchbyid(Long id) {
        return busRepo.findById(id).orElse(null);
    }
    public Bus insertdata(Bus bus) {
        return busRepo.save(bus);
    }
    public Bus updatedata(Long id, Bus bus) {
        Bus b = busRepo.findById(id).orElse(null);
            b.setBusName(bus.getBusName());
            b.setBusNumber(bus.getBusNumber());
            b.setSource(bus.getSource());
            b.setDestination(bus.getDestination());
            b.setDepartureTime(bus.getDepartureTime());
            b.setArrivalTime(bus.getArrivalTime());
            b.setTotalSeats(bus.getTotalSeats());
            b.setAvailableSeats(bus.getAvailableSeats());
            b.setAmount(bus.getAmount());
            return busRepo.save(b);
    }
    public String deletedata(Long id) {
        busRepo.deleteById(id);
        return "Data deleted Successfully";
    }
}
