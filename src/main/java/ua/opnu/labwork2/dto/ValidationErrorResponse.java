package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Map;

@Data
@AllArgsConstructor
@Schema(description = "Структура відповіді при виникненні помилок валідації")
public class ValidationErrorResponse {

    @Schema(description = "Загальне повідомлення про помилку", example = "Помилка валідації вхідних даних")
    private String message;

    @Schema(description = "Мапа помилок, де ключ — назва поля, а значення — опис проблеми",
            example = "{\"phone\": \"Телефон повинен бути у форматі +380XXXXXXXXX\"}")
    private Map<String, String> errors;
}