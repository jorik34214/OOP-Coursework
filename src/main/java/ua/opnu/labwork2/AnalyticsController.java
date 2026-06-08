package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/analytics")
@Hidden
public class AnalyticsController {
    private final BikeService bikeService;
    private final UserService userService;
    private final RideService rideService;

    public AnalyticsController(BikeService bikeService, UserService userService, RideService rideService) {
        this.bikeService = bikeService;
        this.userService = userService;
        this.rideService = rideService;
    }

    @GetMapping("/bikes/count")
    public ResponseEntity<Map<String, Long>> getBikesCount() {
        return ResponseEntity.ok(Map.of("totalBikes", bikeService.countBikes()));
    }

    @GetMapping("/users/count")
    public ResponseEntity<Map<String, Long>> getUsersCount() {
        return ResponseEntity.ok(Map.of("totalUsers", userService.countUsers()));
    }

    @GetMapping("/rides/active")
    public ResponseEntity<Map<String, Integer>> getActiveRidesCount() {
        return ResponseEntity.ok(Map.of("activeRides", rideService.getActiveRides().size()));
    }

    @GetMapping("/bikes/by-type")
    public ResponseEntity<String> getBikesByType() {
        return ResponseEntity.ok("Потребує додаткової логіки агрегації ");
    }

    @GetMapping("/stations/workload")
    public ResponseEntity<String> getStationsWorkload() {
        return ResponseEntity.ok("Аналітика завантаженості станцій OK");
    }
}