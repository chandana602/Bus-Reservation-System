package com.example.BusReservationSystem.Service;
import com.example.BusReservationSystem.Entity.Passenger;
import com.example.BusReservationSystem.Repo.PassengerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PassengerService {
    @Autowired
    private PassengerRepo passengerRepo;

    public List<Passenger> fetchdata() {
        return passengerRepo.findAll();
    }
    public Passenger fetchdatabyid(Long id) {
        return passengerRepo.findById(id).orElse(null);
    }
    public Passenger insertdata(Passenger passenger) {
        return passengerRepo.save(passenger);
    }
    public Passenger updatedata(Long id, Passenger passenger) {
        Passenger p = passengerRepo.findById(id).orElse(null);
            p.setName(passenger.getName());
            p.setAge(passenger.getAge());
            p.setGender(passenger.getGender());
            p.setAddress(passenger.getAddress());
            p.setEmail(passenger.getEmail());
            p.setPhone(passenger.getPhone());
            return passengerRepo.save(p);
    }

    public String deletedata(Long id) {
        passengerRepo.deleteById(id);
        return "Data deleted successfully";
    }
}
