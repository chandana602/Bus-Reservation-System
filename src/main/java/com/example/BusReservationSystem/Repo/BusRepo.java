package com.example.BusReservationSystem.Repo;
import com.example.BusReservationSystem.Entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepo extends JpaRepository<Bus,Long> {
}
