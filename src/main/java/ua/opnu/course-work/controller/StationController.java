package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/stations")
@Hidden
public class StationController {
    private final StationService stationService;

    public StationController(StationService stationService) { this.stationService = stationService; }

    @PostMapping
    public ResponseEntity<Station> createStation(@RequestBody Station station) { return ResponseEntity.ok(stationService.createStation(station)); }

    @GetMapping
    public ResponseEntity<List<Station>> getAllStations() { return ResponseEntity.ok(stationService.getAllStations()); }

    @GetMapping("/{id}")
    public ResponseEntity<Station> getStationById(@PathVariable Long id) { return ResponseEntity.ok(stationService.getStationById(id)); }

    @PutMapping("/{id}")
    public ResponseEntity<Station> updateStation(@PathVariable Long id, @RequestBody Station station) { return ResponseEntity.ok(stationService.updateStation(id, station)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
        stationService.deleteStation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/bikes")
    public ResponseEntity<List<Bike>> getStationBikes(@PathVariable Long id) { return ResponseEntity.ok(stationService.getStationBikes(id)); }
}