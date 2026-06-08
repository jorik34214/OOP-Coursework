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
@RequestMapping("/users")
@Tag(name = "Користувачі", description = "Управління профілями клієнтів системи прокату")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Реєстрація нового користувача",
            description = "Створює нового клієнта в системі. Email та телефон повинні бути унікальними.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Користувача успішно створено",
                    content = @Content(schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userDTO) {
        User user = new User();
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setPhone(userDTO.getPhone());

        User savedUser = userService.createUser(user);
        return ResponseEntity.status(201).body(convertToResponseDTO(savedUser));
    }

    @GetMapping
    @Operation(summary = "Отримати список всіх користувачів",
            description = "Повертає повний перелік усіх зареєстрованих клієнтів.")
    @ApiResponse(responseCode = "200", description = "Успішне отримання списку")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> users = userService.getAllUsers().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати інформацію про користувача за ID",
            description = "Шукає користувача в базі за його унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Користувача знайдено",
                    content = @Content(schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(convertToResponseDTO(user));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані користувача",
            description = "Оновлює інформацію існуючого користувача.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані успішно оновлено",
                    content = @Content(schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено")
    })
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDTO userDTO) {
        User userDetails = new User();
        userDetails.setFirstName(userDTO.getFirstName());
        userDetails.setLastName(userDTO.getLastName());
        userDetails.setEmail(userDTO.getEmail());
        userDetails.setPhone(userDTO.getPhone());

        User updatedUser = userService.updateUser(id, userDetails);
        return ResponseEntity.ok(convertToResponseDTO(updatedUser));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити користувача", description = "Видаляє клієнта із системи за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(hidden = true)
    @GetMapping("/{id}/rides")
    public ResponseEntity<List<Ride>> getUserRides(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserRides(id));
    }

    private UserResponseDTO convertToResponseDTO(User user) {
        UserResponseDTO response = new UserResponseDTO();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        return response;
    }
}