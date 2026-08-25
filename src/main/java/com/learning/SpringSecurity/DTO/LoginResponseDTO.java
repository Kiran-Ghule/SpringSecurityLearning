package com.learning.SpringSecurity.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private Long Id;
    private String accessToken;
    private String refreshToken;
}
