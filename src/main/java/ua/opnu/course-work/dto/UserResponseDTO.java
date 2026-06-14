package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Дані користувача у відповіді сервера")
public class UserResponseDTO {

    @Schema(description = "Унікальний ідентифікатор в базі даних", example = "1")
    private Long id;

    @Schema(description = "Ім'я користувача", example = "Денис")
    private String firstName;

    @Schema(description = "Прізвище користувача", example = "Степаненко")
    private String lastName;

    @Schema(description = "Електронна пошта", example = "9234884@stud.op.edu.ua")
    private String email;

    @Schema(description = "Номер телефону", example = "+380931112233")
    private String phone;
}