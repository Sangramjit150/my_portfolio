package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class SkillDTO {
    @NotBlank(message = "Skill name is required")
    @Size(max = 100)
    private String name;

    @Size(max = 50)
    private String category;

    @Min(value = 1, message = "Proficiency must be between 1 and 100")
    @Max(value = 100, message = "Proficiency must be between 1 and 100")
    private Integer proficiencyLevel;

    @Size(max = 50)
    private String iconClass;

    private Integer displayOrder;
}
