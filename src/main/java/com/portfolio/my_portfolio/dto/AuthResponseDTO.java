package com.portfolio.my_portfolio.dto;



import lombok.Data;

@Data
public class AuthResponseDTO {
    private String token;
    private String username;
    private String email;
}