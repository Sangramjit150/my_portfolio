package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class LoginRequestDTO {
    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}