package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Структура відповіді сервера у разі виникнення помилки")
public class ApiErrorResponse {
    @Schema(description = "Повідомлення про помилку", example = "Об'єкт з таким ID не знайдено")
    private String message;
    @Schema(description = "HTTP код статусу", example = "404")
    private int status;
}