package ua.opnu.labwork2;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BikeService {
    private final BikeRepository bikeRepository;
    private final BikeTypeRepository bikeTypeRepository;

    public BikeService(BikeRepository bikeRepository, BikeTypeRepository bikeTypeRepository) {
        this.bikeRepository = bikeRepository;
        this.bikeTypeRepository = bikeTypeRepository;
    }

    public Bike createBike(Bike bike) {
        return bikeRepository.save(bike);
    }

    public List<Bike> getAllBikes() {
        return bikeRepository.findAll();
    }

    public Bike getBikeById(Long id) {
        return bikeRepository.findById(id).orElseThrow();
    }

    public Bike updateBike(Long id, Bike updated) {
        Bike bike = getBikeById(id);
        bike.setModel(updated.getModel());
        bike.setStatus(updated.getStatus());
        bike.setBatteryLevel(updated.getBatteryLevel());
        return bikeRepository.save(bike);
    }

    public void deleteBike(Long id) {
        bikeRepository.deleteById(id);
    }

    public List<Bike> getBikesByStation(Long stationId) {
        return bikeRepository.findByStationId(stationId);
    }

    public Bike addTypeToBike(Long id, Long typeId) {
        Bike bike = getBikeById(id);
        BikeType type = bikeTypeRepository.findById(typeId).orElseThrow();
        bike.getBikeTypes().add(type);
        return bikeRepository.save(bike);
    }

    public Bike removeTypeFromBike(Long id, Long typeId) {
        Bike bike = getBikeById(id);
        BikeType type = bikeTypeRepository.findById(typeId).orElseThrow();
        bike.getBikeTypes().remove(type);
        return bikeRepository.save(bike);
    }

    public List<Bike> searchBikes(String query) {
        return bikeRepository.findByModelContainingIgnoreCase(query);
    }

    public long countBikes() {
        return bikeRepository.count();
    }
}
