package com.example.datacontrol.config;
import com.example.datacontrol.model.AppUser;
import com.example.datacontrol.model.Role;
import com.example.datacontrol.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
public class AdminInitializer implements ApplicationRunner {
 private final UserRepository users; private final PasswordEncoder encoder; private final String name,email,password;
 public AdminInitializer(UserRepository users,PasswordEncoder encoder,@Value("${app.admin.name}") String name,@Value("${app.admin.email}") String email,@Value("${app.admin.password}") String password){this.users=users;this.encoder=encoder;this.name=name;this.email=email;this.password=password;}
 @Override public void run(ApplicationArguments args){if(!users.existsByEmailIgnoreCase(email)){users.save(new AppUser(name,email.toLowerCase(),encoder.encode(password),Role.ADMIN));}}
}
