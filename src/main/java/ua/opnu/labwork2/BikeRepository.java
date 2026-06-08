package ua.opnu.labwork2;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BikeRepository extends JpaRepository<Bike, Long> {
    List<Bike> findByStationId(Long stationId);

    List<Bike> findByModelContainingIgnoreCase(String model);
}
