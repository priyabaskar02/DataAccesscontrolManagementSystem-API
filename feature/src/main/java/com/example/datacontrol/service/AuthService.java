package com.example.datacontrol.service;
import com.example.datacontrol.dto.*;
import com.example.datacontrol.exception.ConflictException;
import com.example.datacontrol.model.AppUser;
import com.example.datacontrol.model.Role;
import com.example.datacontrol.repository.UserRepository;
import com.example.datacontrol.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager authManager;private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,AuthenticationManager authManager,JwtService jwt){this.users=users;this.encoder=encoder;this.authManager=authManager;this.jwt=jwt;}
 public AuthResponse register(RegisterRequest r){String email=r.email().trim().toLowerCase();if(users.existsByEmailIgnoreCase(email))throw new ConflictException("An account with this email already exists");AppUser u=users.save(new AppUser(r.name().trim(),email,encoder.encode(r.password()),Role.USER));return response(u);}
 public AuthResponse login(LoginRequest r){authManager.authenticate(new UsernamePasswordAuthenticationToken(r.email().trim().toLowerCase(),r.password()));AppUser u=users.findByEmailIgnoreCase(r.email()).orElseThrow();return response(u);}
 private AuthResponse response(AppUser u){return new AuthResponse(jwt.generateToken(u.getEmail(),u.getRole().name()),"Bearer",u.getId(),u.getName(),u.getEmail(),u.getRole());}
}
