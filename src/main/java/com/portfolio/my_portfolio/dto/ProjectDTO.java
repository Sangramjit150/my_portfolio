package com.portfolio.my_portfolio.dto;


import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class ProjectDTO {
    @NotBlank(message = "Project title is required")
    @Size(max = 200)
    private String title;

    private String description;

    @Size(max = 255)
    private String imageUrl;

    @Size(max = 255)
    private String githubUrl;

    @Size(max = 255)
    private String liveDemoUrl;

    @Size(max = 50)
    private String category;

    @Size(max = 500)
    private String technologies;

    private Boolean featured;

    private Integer displayOrder;
}
