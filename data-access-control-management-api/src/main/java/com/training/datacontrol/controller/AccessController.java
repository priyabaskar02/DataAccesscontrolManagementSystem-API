package com.training.datacontrol.controller;

import com.training.datacontrol.dto.AssignAccessRequest;
import com.training.datacontrol.model.AccessMapping;
import com.training.datacontrol.model.AppUser;
import com.training.datacontrol.repository.UserRepository;
import com.training.datacontrol.service.AccessService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/access")
public class AccessController {
    private final AccessService service;
    private final UserRepository users;

    public AccessController(AccessService service, UserRepository users) {
        this.service = service;
        this.users = users;
    }

    private AppUser currentUser(Authentication auth) {
        return users.findById(auth.getName()).orElseThrow();
    }

    @PostMapping("/assign")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public AccessMapping assign(@Valid @RequestBody AssignAccessRequest request, Authentication auth) {
        return service.assign(request, currentUser(auth));
    }

    @DeleteMapping("/revoke")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revoke(@Valid @RequestBody AssignAccessRequest request) {
        service.revoke(request);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<AccessMapping> allMappings() { return service.all(); }

    @GetMapping("/my")
    public List<AccessMapping> myMappings(Authentication auth) {
        return service.forUser(currentUser(auth).getId());
    }
}
