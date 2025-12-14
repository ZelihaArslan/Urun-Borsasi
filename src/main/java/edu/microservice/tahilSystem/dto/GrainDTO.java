package edu.microservice.tahilSystem.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class GrainDTO {
    private Long id;
    private String name;
    private double indexValue;
    private BigDecimal price;
    private String imagePath;
    private String description;
}
