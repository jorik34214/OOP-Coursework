package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/search")
@Hidden
public class SearchController {
    private final BikeService bikeService;
    private final UserService userService;
    private final StationService stationService;

    public SearchController(BikeService bikeService, UserService userService, StationService stationService) {
        this.bikeService = bikeService;
        this.userService = userService;
        this.stationService = stationService;
    }

    @GetMapping("/bikes")
    public ResponseEntity<List<ua.opnu.labwork2.Bike>> searchBikes(@RequestParam String query) {
        return ResponseEntity.ok(bikeService.searchBikes(query));
    }

    @GetMapping("/users")
    public ResponseEntity<List<ua.opnu.labwork2.User>> searchUsers(@RequestParam String query) {
        return ResponseEntity.ok(userService.searchUsers(query));
    }

    @GetMapping("/stations")
    public ResponseEntity<List<ua.opnu.labwork2.Station>> searchStations(@RequestParam String query) {
        return ResponseEntity.ok(stationService.searchStations(query));
    }
}