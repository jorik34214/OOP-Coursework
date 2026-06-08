package ua.opnu.labwork2;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BikeRequestDTO {

    @NotBlank(message = "Модель велосипеда не може бути порожньою")
    private String model;

    @NotNull(message = "Статус велосипеда має бути вказаний")
    private String status; // Передаємо як String, а в контролері замапимо на Enum

    @NotNull(message = "Рівень заряду не може бути порожнім")
    @Min(value = 0, message = "Заряд не може бути меншим за 0%")
    @Max(value = 100, message = "Заряд не може бути більшим за 100%")
    private Integer batteryLevel;
}