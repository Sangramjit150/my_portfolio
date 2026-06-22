package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
public class ExperienceDTO {
    @NotBlank(message = "Job title is required")
    @Size(max = 100)
    private String jobTitle;

    @NotBlank(message = "Company name is required")
    @Size(max = 100)
    private String company;

    @Size(max = 255)
    private String companyLogo;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCurrent;

    private String description;

    private Integer displayOrder;
}