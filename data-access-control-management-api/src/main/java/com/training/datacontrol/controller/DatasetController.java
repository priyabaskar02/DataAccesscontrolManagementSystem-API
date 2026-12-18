package com.training.datacontrol.controller;

import com.training.datacontrol.dto.DatasetRequest;
import com.training.datacontrol.model.AppUser;
import com.training.datacontrol.model.Dataset;
import com.training.datacontrol.repository.UserRepository;
import com.training.datacontrol.service.DatasetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets")
public class DatasetController {
    private final DatasetService service;
    private final UserRepository users;

    public DatasetController(DatasetService service, UserRepository users) {
        this.service = service;
        this.users = users;
    }

    private AppUser currentUser(Authentication auth) {
        return users.findById(auth.getName()).orElseThrow();
    }

    @GetMapping
    public List<Dataset> list(Authentication auth) {
        return service.listFor(currentUser(auth));
    }

    @GetMapping("/{id}")
    public Dataset get(@PathVariable String id, Authentication auth) {
        return service.getById(id, currentUser(auth));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public Dataset create(@Valid @RequestBody DatasetRequest request, Authentication auth) {
        return service.create(request, currentUser(auth));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Dataset update(@PathVariable String id, @Valid @RequestBody DatasetRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { service.delete(id); }
}
