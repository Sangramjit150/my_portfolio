package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class ContactMessageDTO {
    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100)
    private String email;

    @Size(max = 200)
    private String subject;

    @NotBlank(message = "Message is required")
    private String message;
}