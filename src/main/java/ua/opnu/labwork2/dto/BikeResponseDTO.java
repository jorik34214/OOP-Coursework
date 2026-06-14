package ua.opnu.labwork2;

import lombok.Data;

@Data
public class BikeResponseDTO {
    private Long id;
    private String model;
    private String status;
    private Integer batteryLevel;
}
