package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Запит на створення або оновлення користувача")
public class UserRequestDTO {

    @Schema(description = "Ім'я користувача", example = "Денис", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50, message = "Ім'я повинно містити від 2 до 50 символів")
    private String firstName;

    @Schema(description = "Прізвище користувача", example = "Степаненко", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50, message = "Прізвище повинно містити від 2 до 50 символів")
    private String lastName;

    @Schema(description = "Електронна пошта користувача", example = "9234884@stud.op.edu.ua", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Email не може бути порожнім")
    @Email(message = "Некоректний формат email")
    private String email;

    @Schema(description = "Номер мобільного телефону в українському форматі", example = "+380931112233", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Телефон не може бути порожнім")
    @Pattern(regexp = "^\\+380\\d{9}$", message = "Телефон повинен бути у форматі +380XXXXXXXXX")
    private String phone;
}