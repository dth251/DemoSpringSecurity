package org.example.demospringsecurity.dto.Reponse;

import lombok.*;

@Getter @AllArgsConstructor
public class RegisterResponse {
    private Long   userId;
    private String username;
    private String email;
    private String message;
}