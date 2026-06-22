package com.portfolio.my_portfolio.dto;



import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
public class ProfileDTO {
    @NotBlank(message = "Full name is required")
    @Size(max = 100)
    private String fullName;

    @Size(max = 200)
    private String title;

    private String bio;

    @Email(message = "Invalid email format")
    @Size(max = 100)
    private String email;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number")
    @Size(max = 20)
    private String phone;

    @Size(max = 100)
    private String location;

    @Pattern(regexp = "^(https?://)?([\\w-]+\\.)+[\\w-]+(/[\\w-./?%&=]*)?$",
            message = "Invalid URL format")
    @Size(max = 255)
    private String githubUrl;

    @Size(max = 255)
    private String linkedinUrl;

    @Size(max = 255)
    private String twitterUrl;

    @Size(max = 255)
    private String profileImageUrl;

    @Size(max = 255)
    private String resumeUrl;
}
