package com.training.datacontrol.service;

import com.training.datacontrol.dto.AuthResponse;
import com.training.datacontrol.dto.LoginRequest;
import com.training.datacontrol.dto.RegisterRequest;
import com.training.datacontrol.model.AppUser;
import com.training.datacontrol.model.Role;
import com.training.datacontrol.repository.UserRepository;
import com.training.datacontrol.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final String adminRegistrationKey;

    public AuthService(UserRepository users, PasswordEncoder encoder,
                       AuthenticationManager authenticationManager, JwtService jwtService,
                       @Value("${app.admin.registration-key}") String adminRegistrationKey) {
        this.users = users;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.adminRegistrationKey = adminRegistrationKey;
    }

    public AuthResponse register(RegisterRequest request, boolean admin, String suppliedKey) {
        if (users.existsByEmail(request.email().toLowerCase())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }
        if (admin && (suppliedKey == null || !adminRegistrationKey.equals(suppliedKey))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Valid admin registration key required");
        }
        AppUser user = new AppUser(request.fullName().trim(), request.email().toLowerCase(),
                encoder.encode(request.password()), admin ? Role.ADMIN : Role.USER);
        user = users.save(user);
        return response(user);
    }

    public AuthResponse login(LoginRequest request) {
        AppUser user = users.findByEmail(request.email().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getId(), request.password()));
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        return response(user);
    }

    private AuthResponse response(AppUser user) {
        return new AuthResponse(jwtService.generateToken(user), "Bearer",
                user.getId(), user.getFullName(), user.getEmail(), user.getRole().name());
    }
}
