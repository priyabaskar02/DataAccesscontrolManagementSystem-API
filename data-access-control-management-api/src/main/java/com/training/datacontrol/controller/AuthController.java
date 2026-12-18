package com.training.datacontrol.controller;

import com.training.datacontrol.dto.AuthResponse;
import com.training.datacontrol.dto.LoginRequest;
import com.training.datacontrol.dto.RegisterRequest;
import com.training.datacontrol.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, false, null);
    }

    @PostMapping("/register-admin")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registerAdmin(@Valid @RequestBody RegisterRequest request,
                                      @RequestHeader(value = "X-Admin-Registration-Key", required = false) String key) {
        return authService.register(request, true, key);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
