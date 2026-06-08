package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
@Hidden
public class BikeTypeController {
    private final BikeTypeService bikeTypeService;
    private final BikeService bikeService;

    public BikeTypeController(BikeTypeService bikeTypeService, BikeService bikeService) {
        this.bikeTypeService = bikeTypeService;
        this.bikeService = bikeService;
    }

    @PostMapping("/bike-types")
    public ResponseEntity<BikeType> createBikeType(@RequestBody BikeType type) {
        return ResponseEntity.ok(bikeTypeService.createBikeType(type));
    }

    @GetMapping("/bike-types")
    public ResponseEntity<List<BikeType>> getAllBikeTypes() {
        return ResponseEntity.ok(bikeTypeService.getAllBikeTypes());
    }

    @GetMapping("/bike-types/{id}")
    public ResponseEntity<BikeType> getBikeTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(bikeTypeService.getBikeTypeById(id));
    }

    @DeleteMapping("/bike-types/{id}")
    public ResponseEntity<Void> deleteBikeType(@PathVariable Long id) {
        bikeTypeService.deleteBikeType(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bikes/{id}/types/{typeId}")
    public ResponseEntity<Bike> addTypeToBike(@PathVariable Long id, @PathVariable Long typeId) {
        return ResponseEntity.ok(bikeService.addTypeToBike(id, typeId));
    }

    @DeleteMapping("/bikes/{id}/types/{typeId}")
    public ResponseEntity<Bike> removeTypeFromBike(@PathVariable Long id, @PathVariable Long typeId) {
        return ResponseEntity.ok(bikeService.removeTypeFromBike(id, typeId));
    }
}