package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
public class EducationDTO {
    @NotBlank(message = "Degree is required")
    @Size(max = 100)
    private String degree;

    @NotBlank(message = "Institution is required")
    @Size(max = 100)
    private String institution;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCurrent;

    private String description;

    private Integer displayOrder;
}