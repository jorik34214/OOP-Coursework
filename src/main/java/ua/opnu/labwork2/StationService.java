package ua.opnu.labwork2;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationService {
    private final StationRepository stationRepository;

    public StationService(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public Station createStation(Station station) {
        return stationRepository.save(station);
    }

    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    public Station getStationById(Long id) {
        return stationRepository.findById(id).orElseThrow();
    }

    public Station updateStation(Long id, Station updated) {
        Station station = getStationById(id);
        station.setName(updated.getName());
        station.setCity(updated.getCity());
        station.setCapacity(updated.getCapacity());
        return stationRepository.save(station);
    }

    public void deleteStation(Long id) {
        stationRepository.deleteById(id);
    }

    public List<Bike> getStationBikes(Long id) {
        return getStationById(id).getBikes();
    }

    public List<Station> searchStations(String query) {
        return stationRepository.findByNameContainingIgnoreCase(query);
    }
}