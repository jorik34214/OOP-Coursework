package ua.opnu.labwork2;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {
    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride startRide(Ride ride) {
        ride.setStartTime(LocalDateTime.now());
        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride getRideById(Long id) {
        return rideRepository.findById(id).orElseThrow();
    }

    public void deleteRide(Long id) {
        rideRepository.deleteById(id);
    }

    public Ride finishRide(Long id) {
        Ride ride = getRideById(id);
        ride.setEndTime(LocalDateTime.now());
        ride.setDistanceKm(5.4); // Симуляція пройденої відстані
        return rideRepository.save(ride);
    }

    public List<Ride> getActiveRides() {
        return rideRepository.findByEndTimeIsNull();
    }
}