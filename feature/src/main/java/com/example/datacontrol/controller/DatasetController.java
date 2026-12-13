package com.example.datacontrol.controller;
import com.example.datacontrol.dto.*;
import com.example.datacontrol.model.Dataset;
import com.example.datacontrol.service.DatasetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/datasets")
public class DatasetController {
 private final DatasetService service;public DatasetController(DatasetService service){this.service=service;}
 @GetMapping public List<Dataset> list(Authentication auth){return service.listFor(auth.getName());}
 @GetMapping("/{id}") public Dataset get(@PathVariable String id,Authentication auth){return service.getForUser(id,auth.getName());}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) @PreAuthorize("hasRole('ADMIN')") public Dataset create(@Valid @RequestBody DatasetRequest r,Authentication auth){return service.create(r,auth.getName());}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public Dataset update(@PathVariable String id,@Valid @RequestBody DatasetRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @PreAuthorize("hasRole('ADMIN')") public void delete(@PathVariable String id){service.delete(id);}
}
