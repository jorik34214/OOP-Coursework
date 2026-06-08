package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/bikes")
@Tag(name = "Велосипеди", description = "Управління парком велосипедів та їх станом")
public class BikeController {
    private final BikeService bikeService;

    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @PostMapping
    @Operation(summary = "Додати новий велосипед", description = "Реєструє новий велосипед у системі.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Велосипед успішно створено",
                    content = @Content(schema = @Schema(implementation = BikeResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<BikeResponseDTO> createBike(@Valid @RequestBody BikeRequestDTO bikeDTO) {
        Bike bike = new Bike();
        bike.setModel(bikeDTO.getModel());
        bike.setStatus(BikeStatus.valueOf(bikeDTO.getStatus().toUpperCase()));
        bike.setBatteryLevel(bikeDTO.getBatteryLevel());

        Bike savedBike = bikeService.createBike(bike);
        return ResponseEntity.ok(convertToResponseDTO(savedBike));
    }

    @GetMapping
    @Operation(summary = "Отримати список всіх велосипедів", description = "Повертає перелік усіх велосипедів у системі.")
    @ApiResponse(responseCode = "200", description = "Успішне отримання списку")
    public ResponseEntity<List<BikeResponseDTO>> getAllBikes() {
        List<BikeResponseDTO> bikes = bikeService.getAllBikes().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(bikes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати інформацію про велосипед", description = "Повертає дані велосипеда за його унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Велосипед знайдено",
                    content = @Content(schema = @Schema(implementation = BikeResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Велосипед не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<BikeResponseDTO> getBikeById(@PathVariable Long id) {
        Bike bike = bikeService.getBikeById(id);
        return ResponseEntity.ok(convertToResponseDTO(bike));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані велосипеда", description = "Оновлює модель, статус та рівень заряду велосипеда.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані оновлено",
                    content = @Content(schema = @Schema(implementation = BikeResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Велосипед не знайдено")
    })
    public ResponseEntity<BikeResponseDTO> updateBike(@PathVariable Long id, @Valid @RequestBody BikeRequestDTO bikeDTO) {
        Bike bikeDetails = new Bike();
        bikeDetails.setModel(bikeDTO.getModel());
        bikeDetails.setStatus(BikeStatus.valueOf(bikeDTO.getStatus().toUpperCase()));
        bikeDetails.setBatteryLevel(bikeDTO.getBatteryLevel());

        Bike updatedBike = bikeService.updateBike(id, bikeDetails);
        return ResponseEntity.ok(convertToResponseDTO(updatedBike));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити велосипед", description = "Видаляє велосипед із системи.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Велосипед не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteBike(@PathVariable Long id) {
        bikeService.deleteBike(id);
        return ResponseEntity.noContent().build();
    }

    private BikeResponseDTO convertToResponseDTO(Bike bike) {
        BikeResponseDTO response = new BikeResponseDTO();
        response.setId(bike.getId());
        response.setModel(bike.getModel());
        response.setStatus(bike.getStatus().toString());
        response.setBatteryLevel(bike.getBatteryLevel());
        return response;
    }
}