package org.example.demospringsecurity.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.demospringsecurity.Service.RegisterService;
import org.example.demospringsecurity.dto.Reponse.RegisterResponse;
import org.example.demospringsecurity.dto.request.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = registerService.register(request);
        return ResponseEntity.status(201).body(response);
    }
}
